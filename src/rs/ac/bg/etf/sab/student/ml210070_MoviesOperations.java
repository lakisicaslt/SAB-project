package rs.ac.bg.etf.sab.student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import rs.ac.bg.etf.sab.operations.MoviesOperations;

public class ml210070_MoviesOperations implements MoviesOperations {

	@Override
	public Integer addGenreToMovie(Integer arg0, Integer arg1) {
        if (arg0 == null || arg1 == null) return null;

        Connection conn = DB.getinstance().getConnection();

        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT 1 FROM Movies WHERE MovieId = ?")) {
            ps.setInt(1, arg0);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
            }
        } catch (SQLException e) { return null; }

        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT 1 FROM Genres WHERE GenreId = ?")) {
            ps.setInt(1, arg1);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
            }
        } catch (SQLException e) { return null; }

        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT 1 FROM MovieGenre WHERE MovieId = ? AND GenreId = ?")) {
            ps.setInt(1, arg0);
            ps.setInt(2, arg1);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return null; // već postoji veza
            }
        } catch (SQLException e) { return null; }

        try (PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO MovieGenre (MovieId, GenreId) VALUES (?, ?)")) {
            ps.setInt(1, arg0);
            ps.setInt(2, arg1);
            if (ps.executeUpdate() > 0) return arg0; // po specifikaciji vraćamo movieId
        } catch (SQLException e) { return null; }

        return null;
	}

	@Override
	public Integer addMovie(String arg0, Integer arg1, String arg2) {
        Connection conn = DB.getinstance().getConnection();
        String insertMovieSql = "INSERT INTO Movies(Title, Director) VALUES(?, ?)";
        String insertLinkSql  = "INSERT INTO MovieGenre(MovieId, GenreId) VALUES(?, ?)";
        String checkGenreSql  = "SELECT 1 FROM Genres WHERE GenreId = ?";

        try {
            conn.setAutoCommit(false);


            Integer movieId = null;
            try (PreparedStatement psMovie =
                         conn.prepareStatement(insertMovieSql, Statement.RETURN_GENERATED_KEYS)) {

                psMovie.setString(1, arg0);
                psMovie.setString(2, arg2);

                if (psMovie.executeUpdate() == 0) {
                    conn.rollback();
                    conn.setAutoCommit(true);
                    return null;
                }
                try (ResultSet rs = psMovie.getGeneratedKeys()) {
                    if (rs.next()) movieId = rs.getInt(1);
                }
            }
            if (movieId == null) {
                conn.rollback();
                conn.setAutoCommit(true);
                return null;
            }

            // 2) ako je žanr zadat, proveri pa napravi vezu
            if (arg1 != null) {
                boolean genreExists = false;
                try (PreparedStatement psCheck = conn.prepareStatement(checkGenreSql)) {
                    psCheck.setInt(1, arg1);
                    try (ResultSet rs = psCheck.executeQuery()) {
                        genreExists = rs.next();
                    }
                }
                if (!genreExists) {
                    return movieId;
                } else {
                    try (PreparedStatement psLink = conn.prepareStatement(insertLinkSql)) {
                        psLink.setInt(1, movieId);
                        psLink.setInt(2, arg1);
                        psLink.executeUpdate();
                    }
                }
            }

            conn.commit();
            conn.setAutoCommit(true);
            return movieId;

        } catch (SQLException e) {
            try { conn.rollback(); } catch (SQLException ignore) {}
            try { conn.setAutoCommit(true); } catch (SQLException ignore) {}
            return null;
        }
	}

	@Override
	public List<Integer> getAllMovieIds() {
		Connection conn = DB.getinstance().getConnection();
		String query = "select movieid from movies";
		List<Integer> lista = new ArrayList<Integer>();
		
		try(PreparedStatement ps = conn.prepareStatement(query);) {
			
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				lista.add(rs.getInt(1));
			}
			return lista;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
		
		return lista;
	}

	@Override
	public List<Integer> getGenreIdsForMovie(Integer arg0) {
		Connection conn = DB.getinstance().getConnection();
		String query = "select genreid from moviegenre where movieid = (?)";
		List<Integer> lista = new ArrayList<Integer>();
		
		try(PreparedStatement ps = conn.prepareStatement(query);) {
			
			ps.setInt(1, arg0);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				lista.add(rs.getInt(1));
			}
			return lista;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
		
		return lista;
	}

	@Override
	public List<Integer> getMovieIds(String arg0, String arg1) {
		Connection conn = DB.getinstance().getConnection();
		String query = "select movieid from movies where title = (?) and director = (?)";
		List<Integer> lista = new ArrayList<Integer>();
		
		try(PreparedStatement ps = conn.prepareStatement(query);) {
			ps.setString(1, arg0);
			ps.setString(2, arg1);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				lista.add(rs.getInt(1));
			}
			return lista;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
		
		return lista;
	}

	@Override
	public List<Integer> getMovieIdsByDirector(String arg0) {
		Connection conn = DB.getinstance().getConnection();
		String query = "select movieid from movies where director = (?)";
		List<Integer> lista = new ArrayList<Integer>();
		
		try(PreparedStatement ps = conn.prepareStatement(query);) {
			ps.setString(1, arg0);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				lista.add(rs.getInt(1));
			}
			return lista;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
		
		return lista;
	}

	@Override
	public List<Integer> getMovieIdsByGenre(Integer arg0) {
		Connection conn = DB.getinstance().getConnection();
		String query = "select movieid from MovieGenre where genreid = (?)";
		List<Integer> lista = new ArrayList<Integer>();
		
		try(PreparedStatement ps = conn.prepareStatement(query);) {
			ps.setInt(1, arg0);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				lista.add(rs.getInt(1));
			}
			return lista;
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		
		
		return lista;
	}

	@Override
	public Integer removeGenreFromMovie(Integer arg0, Integer arg1) {
		Connection conn = DB.getinstance().getConnection();
	    String sql = "DELETE FROM MovieGenre WHERE MovieId = ? AND GenreId = ?";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, arg0);
	        ps.setInt(2, arg1);

	        int affected = ps.executeUpdate();
	        if (affected > 0) {
	            return arg0;  // uspešno obrisano
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null;  // nije postojao ili nije obrisan
	}

	@Override
	public Integer removeMovie(Integer arg0) {
		
		Connection conn = DB.getinstance().getConnection();
	    if (conn == null) return null;

	    String delRatings   = "DELETE FROM Ratings   WHERE MovieId = ?";
	    String delWatchlist = "DELETE FROM Watchlist WHERE MovieId = ?";
	    String delMovieTag  = "DELETE FROM MovieTag  WHERE MovieId = ?";
	    String delMovieGen  = "DELETE FROM MovieGenre WHERE MovieId = ?";
	    String delMovie     = "DELETE FROM Movies    WHERE MovieId = ?";

	    try {
	        conn.setAutoCommit(false);

	        try (PreparedStatement ps = conn.prepareStatement(delRatings))   { ps.setInt(1, arg0); ps.executeUpdate(); }
	        try (PreparedStatement ps = conn.prepareStatement(delWatchlist)) { ps.setInt(1, arg0); ps.executeUpdate(); }
	        try (PreparedStatement ps = conn.prepareStatement(delMovieTag))  { ps.setInt(1, arg0); ps.executeUpdate(); }
	        try (PreparedStatement ps = conn.prepareStatement(delMovieGen))  { ps.setInt(1, arg0); ps.executeUpdate(); }

	        int affected;
	        try (PreparedStatement ps = conn.prepareStatement(delMovie)) {
	            ps.setInt(1, arg0);
	            affected = ps.executeUpdate();
	        }

	        if (affected > 0) { conn.commit(); return arg0; }
	        conn.rollback();   return null;   // film nije postojao
	    } catch (SQLException e) {
	        try { conn.rollback(); } catch (SQLException ignore) {}
	        return null;
	    } finally {
	        try { conn.setAutoCommit(true); } catch (SQLException ignore) {}
	    }
		
	}

	@Override
	public Integer updateMovieDirector(Integer arg0, String arg1) {
		Connection conn = DB.getinstance().getConnection();
	    String sql = "Update movies set director = (?) where movieid = (?)";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setString(1, arg1);
	        ps.setInt(2, arg0);

	        int affected = ps.executeUpdate();
	        if (affected > 0) {
	            return arg0;  // uspešno updateovan
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null;  // nije postojao ili nije obrisan
	}

	@Override
	public Integer updateMovieTitle(Integer arg0, String arg1) {
		Connection conn = DB.getinstance().getConnection();
	    String sql = "Update movies set title = (?) where movieid = (?)";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setString(1, arg1);
	        ps.setInt(2, arg0);

	        int affected = ps.executeUpdate();
	        if (affected > 0) {
	            return arg0;  // uspešno updateovan
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null;  // nije postojao ili nije obrisan;
	}

}
