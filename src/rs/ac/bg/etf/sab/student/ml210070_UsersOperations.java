package rs.ac.bg.etf.sab.student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import rs.ac.bg.etf.sab.operations.UsersOperations;

public class ml210070_UsersOperations implements UsersOperations {

    private Connection conn() {
        return DB.getinstance().getConnection();
    }

    @Override
    public Integer addUser(String arg0) {
        if (arg0 == null || arg0.isBlank()) return null;

        String sql = "INSERT INTO dbo.Users (Username) VALUES (?)";
        try (PreparedStatement ps = conn().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, arg0);
            int affected = ps.executeUpdate();
            if (affected == 0) return null;

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            return null;
        }
        return null;
    }

    @Override
    public Integer updateUser(Integer arg0, String arg1) {
        if (arg0 == null || arg1 == null || arg1.isBlank()) return null;

        String sql = "UPDATE dbo.Users SET Username = ? WHERE UserId = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, arg1);
            ps.setInt(2, arg0);
            int affected = ps.executeUpdate();
            return affected > 0 ? arg0 : null;
        } catch (SQLException e) {
            return null;
        }
    }

    @Override
    public Integer removeUser(Integer arg0) {
        if (arg0 == null) return null;

        Connection c = conn();
        String delRatings   = "DELETE FROM dbo.Ratings   WHERE UserId = ?";
        String delWatchlist = "DELETE FROM dbo.Watchlist WHERE UserId = ?";
        String delUser      = "DELETE FROM dbo.Users     WHERE UserId = ?";

        try {
            c.setAutoCommit(false);

            try (PreparedStatement ps = c.prepareStatement(delRatings))   { ps.setInt(1, arg0); ps.executeUpdate(); }
            try (PreparedStatement ps = c.prepareStatement(delWatchlist)) { ps.setInt(1, arg0); ps.executeUpdate(); }

            int affected;
            try (PreparedStatement ps = c.prepareStatement(delUser)) {
                ps.setInt(1, arg0);
                affected = ps.executeUpdate();
            }

            if (affected > 0) { c.commit(); return arg0; }
            c.rollback();      return null;
        } catch (SQLException e) {
            try { c.rollback(); } catch (SQLException ignore) {}
            return null;
        } finally {
            try { c.setAutoCommit(true); } catch (SQLException ignore) {}
        }
    }

    @Override
    public boolean doesUserExist(String arg0) {
        if (arg0 == null) return false;

        String sql = "SELECT 1 FROM dbo.Users WHERE Username = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, arg0);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public Integer getUserId(String arg0) {
        if (arg0 == null) return null;

        String sql = "SELECT UserId FROM dbo.Users WHERE Username = ?";
        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setString(1, arg0);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            return null;
        }
        return null;
    }

    @Override
    public List<Integer> getAllUserIds() {
        List<Integer> list = new ArrayList<>();
        String sql = "SELECT UserId FROM dbo.Users ORDER BY UserId";
        try (PreparedStatement ps = conn().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(rs.getInt(1));
        } catch (SQLException e) {
            return list;
        }
        return list;
    }

    @Override
    public Integer getRewards(Integer arg0) {
        if (arg0 == null) return 0;

        Connection conn = DB.getinstance().getConnection();
        String sql = "SELECT RewardCount FROM dbo.Users WHERE UserId = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, arg0);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            return 0;
        }
        return 0;
    }

    @Override
    public List<String> getThematicSpecializations(Integer arg0) {
        List<String> list = new ArrayList<>();
        if (arg0 == null) return list;

        String sql =
            "SELECT t.Name, COUNT(*) AS cnt " +
            "FROM dbo.Ratings r " +
            "JOIN dbo.MovieTag mt ON mt.MovieId = r.MovieId " +
            "JOIN dbo.Tags t      ON t.TagId    = mt.TagId " +
            "WHERE r.UserId = ? AND r.Score >= 8 " +
            "GROUP BY t.Name " +
            "ORDER BY cnt DESC, t.Name ASC";

        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, arg0);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(rs.getString(1));
            }
        } catch (SQLException e) {
            // prazna lista
        }
        return list;
    }


    @Override
    public String getUserDescription(Integer arg0) {
        if (arg0 == null) return "undefined";

        // broj različitih TAGOVA preko filmova koje je korisnik ocenio
        final String qDistinctTags =
                "SELECT COUNT(DISTINCT mt.TagId) " +
                        "FROM dbo.Ratings r " +
                        "JOIN dbo.MovieTag mt ON mt.MovieId = r.MovieId " +
                        "WHERE r.UserId = ?";

        // broj ocenjenih filmova (pošto je PK (UserId,MovieId), COUNT(*) = broj filmova)
        final String qRatedMovies =
                "SELECT COUNT(*) FROM dbo.Ratings WHERE UserId = ?";

        int distinctTags = 0;
        int ratedMovies  = 0;

        try (PreparedStatement ps = conn().prepareStatement(qDistinctTags)) {
            ps.setInt(1, arg0);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) distinctTags = rs.getInt(1);
            }
        } catch (SQLException e) {
            return "undefined";
        }

        try (PreparedStatement ps = conn().prepareStatement(qRatedMovies)) {
            ps.setInt(1, arg0);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) ratedMovies = rs.getInt(1);
            }
        } catch (SQLException e) {
            return "undefined";
        }

        if (ratedMovies < 10) return "undefined";
        if (distinctTags >= 10) return "curious";
        return "focused";
    }

    @Override
    public List<Integer> getRecommendedMoviesFromFavoriteGenres(Integer arg0) {
        List<Integer> rec = new ArrayList<>();
        if (arg0 == null) return rec;

        final String sql =
                // 1) omiljeni žanrovi korisnika: AVG ocena >= 8
                "WITH FavGenres AS ( " +
                        "    SELECT mg.GenreId " +
                        "    FROM dbo.Ratings r " +
                        "    JOIN dbo.MovieGenre mg ON mg.MovieId = r.MovieId " +
                        "    WHERE r.UserId = ? " +
                        "    GROUP BY mg.GenreId " +
                        "    HAVING AVG(CAST(r.Score AS DECIMAL(10,3))) >= 8.0 " +
                        "), " +
                        // 2) kandidati su filmovi iz tih žanrova
                        "CandidateMovies AS ( " +
                        "    SELECT DISTINCT m.MovieId " +
                        "    FROM dbo.Movies m " +
                        "    JOIN dbo.MovieGenre mg ON mg.MovieId = m.MovieId " +
                        "    WHERE mg.GenreId IN (SELECT GenreId FROM FavGenres) " +
                        "), " +
                        // 3) statistika filmova (broj ocena + prosek)
                        "MovieStats AS ( " +
                        "    SELECT r.MovieId, COUNT(*) AS NumRatings, " +
                        "           AVG(CAST(r.Score AS DECIMAL(10,3))) AS AvgRating " +
                        "    FROM dbo.Ratings r " +
                        "    GROUP BY r.MovieId " +
                        ") " +
                        // 4) isključi filmove koje je korisnik već ocenio / stavio na watchlistu
                        "SELECT c.MovieId " +
                        "FROM CandidateMovies c " +
                        "JOIN MovieStats ms ON ms.MovieId = c.MovieId " +
                        "LEFT JOIN dbo.Ratings    er ON er.MovieId = c.MovieId AND er.UserId = ? " +
                        "LEFT JOIN dbo.Watchlist  ew ON ew.MovieId = c.MovieId AND ew.UserId = ? " +
                        "WHERE er.MovieId IS NULL " +
                        "  AND ew.MovieId IS NULL " +
                        // 5) pragovi kao u tvojoj referentnoj SP:
                        "  AND ( (ms.NumRatings >= 4 AND ms.AvgRating >= 7.5) " +
                        "     OR (ms.NumRatings <  4 AND ms.AvgRating >= 9.0) ) " +
                        // 6) sortiranje: veći prosek pa manji MovieId
                        "ORDER BY ms.AvgRating DESC, c.MovieId ASC";

        try (PreparedStatement ps = conn().prepareStatement(sql)) {
            ps.setInt(1, arg0); // FavGenres: UserId
            ps.setInt(2, arg0); // Ratings exclude: UserId
            ps.setInt(3, arg0); // Watchlist exclude: UserId

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) rec.add(rs.getInt(1));
            }
        } catch (SQLException e) {
            return rec;
        }
        return rec;
    }
}
