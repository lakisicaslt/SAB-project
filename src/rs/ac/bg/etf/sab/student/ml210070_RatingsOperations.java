package rs.ac.bg.etf.sab.student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import rs.ac.bg.etf.sab.operations.RatingsOperations;

public class ml210070_RatingsOperations implements RatingsOperations {

	@Override
	public boolean addRating(Integer arg0, Integer arg1, Integer arg2) {
        if (arg0 == null || arg1 == null || arg2 == null) return false;
        if (arg2 < 1 || arg2 > 10) return false; // valid range

        Connection conn = DB.getinstance().getConnection();
        String sql = "INSERT INTO Ratings (UserId, MovieId, Score) VALUES (?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, arg0);
            ps.setInt(2, arg1);
            ps.setInt(3, arg2);

            boolean ret = ps.executeUpdate() > 0;
            if (ret) {
                try (CallableStatement cs = conn.prepareCall("{CALL dbo.[SP_REWARD_USER_AWARD](?, ?)}")) {
                    cs.setInt(1, arg0);
                    cs.setInt(2, arg1);
                    cs.executeUpdate();
                } catch (SQLException ignore) {  }
            }

            return ret;
        } catch (SQLException e) {
            return false;
        }
	}

	@Override
	public List<Integer> getRatedMoviesByUser(Integer arg0) {
		Connection conn = DB.getinstance().getConnection();
		String query = "select movieid from ratings where userid = (?)";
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
	public Integer getRating(Integer arg0, Integer arg1) {
		Connection conn = DB.getinstance().getConnection();
	    String query = "SELECT Score FROM Ratings WHERE UserId = ? AND MovieId = ?";

	    try (PreparedStatement ps = conn.prepareStatement(query)) {
	        ps.setInt(1, arg0);  // userId
	        ps.setInt(2, arg1);  // movieId
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                return rs.getInt(1); // ili rs.getInt("Score")
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return null;
	}

	@Override
	public List<Integer> getUsersWhoRatedMovie(Integer arg0) {
		Connection conn = DB.getinstance().getConnection();
		String query = "select userid from ratings where movieid = (?)";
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
	public boolean removeRating(Integer arg0, Integer arg1) {

	    Connection conn = DB.getinstance().getConnection();
	    String sql = "DELETE FROM Ratings WHERE UserId = ? AND MovieId = ?";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, arg0);  
	        ps.setInt(2, arg1);   

	        int affected = ps.executeUpdate();
	        return affected > 0;   
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	@Override
	public boolean updateRating(Integer arg0, Integer arg1, Integer arg2) {
	    if (arg2 < 1 || arg2 > 10) return false;

	    Connection conn = DB.getinstance().getConnection();
	    String sql = "UPDATE Ratings SET Score = ? WHERE UserId = ? AND MovieId = ?";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, arg2); 
	        ps.setInt(2, arg0);
	        ps.setInt(3, arg1);

	        int affected = ps.executeUpdate();
	        return affected > 0;   // true ako je uspešno izmenjena ocena
	    } catch (SQLException e) {
	        return false;
	    }
	}

}
