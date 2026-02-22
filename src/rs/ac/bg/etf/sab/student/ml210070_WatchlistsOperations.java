package rs.ac.bg.etf.sab.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import rs.ac.bg.etf.sab.operations.WatchlistsOperations;

public class ml210070_WatchlistsOperations implements WatchlistsOperations {

	@Override
	public boolean addMovieToWatchlist(Integer arg0, Integer arg1) {
		Connection conn = DB.getinstance().getConnection();

	    // 1) proveri da li film već postoji u watchlisti
	    String checkSql = "SELECT 1 FROM Watchlist WHERE UserId = ? AND MovieId = ?";
	    try (PreparedStatement ps = conn.prepareStatement(checkSql)) {
	        ps.setInt(1, arg0);
	        ps.setInt(2, arg1);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                return false; // već je u watchlisti
	            }
	        }
	    } catch (SQLException e) {
	        return false; // greška u proveri
	    }

	    // 2) pokušaj da upišeš
	    String insertSql = "INSERT INTO Watchlist(UserId, MovieId) VALUES (?, ?)";
	    try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
	        ps.setInt(1, arg0);
	        ps.setInt(2, arg1);
	        return ps.executeUpdate() > 0;
	    } catch (SQLException e) {
	        return false; // ako ne postoji user ili movie (FK), ili neka druga greška
	    }
	}

	@Override
	public List<Integer> getMoviesInWatchlist(Integer arg0) {
		List<Integer> list = new ArrayList<>();
	    if (arg0 == null) return list;

	    Connection conn = DB.getinstance().getConnection();
	    String sql = "SELECT MovieId FROM Watchlist WHERE UserId = ?";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, arg0);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                list.add(rs.getInt(1));
	            }
	        }
	    } catch (SQLException e) {
            return list;

        }
	    return list;
	}

	@Override
	public List<Integer> getUsersWithMovieInWatchlist(Integer arg0) {
		List<Integer> list = new ArrayList<>();
	    if (arg0 == null) return list;

	    Connection conn = DB.getinstance().getConnection();
	    String sql = "SELECT UserId FROM Watchlist WHERE MovieId = ?";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, arg0);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                list.add(rs.getInt(1));
	            }
	        }
	    } catch (SQLException e) {
	        return list;
	    }
	    return list;
	}

	@Override
	public boolean isMovieInWatchlist(Integer arg0, Integer arg1) {
		if (arg0 == null || arg1 == null) return false;

	    Connection conn = DB.getinstance().getConnection();
	    String sql = "SELECT 1 FROM Watchlist WHERE UserId = ? AND MovieId = ?";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, arg0);
	        ps.setInt(2, arg1);
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next(); // true ako postoji bar jedan red
	        }
	    } catch (SQLException e) {
	        return false;
	    }
	}

	@Override
	public boolean removeMovieFromWatchlist(Integer arg0, Integer arg1) {
		if (arg0 == null || arg1 == null) return false;

	    Connection conn = DB.getinstance().getConnection();
	    String sql = "DELETE FROM Watchlist WHERE UserId = ? AND MovieId = ?";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, arg0);
	        ps.setInt(2, arg1);
	        return ps.executeUpdate() > 0; // true ako je nešto obrisano
	    } catch (SQLException e) {
	        return false;
	    }
	}

}
