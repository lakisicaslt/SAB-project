package rs.ac.bg.etf.sab.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import rs.ac.bg.etf.sab.operations.GenresOperations;

public class ml210070_GenresOperations implements GenresOperations {
	
	Connection conn = DB.getinstance().getConnection();

	@Override
	public Integer addGenre(String arg0) {
		
		if(this.doesGenreExist(arg0) == true) {
			return null;
		}
		
		String sql = "insert into Genres(Name) values(?)";
	    try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
	        ps.setString(1, arg0);
	        int affected = ps.executeUpdate();
	        if (affected == 0) {
	            return null;
	        }
	        try (ResultSet rs = ps.getGeneratedKeys()) {
	            if (rs.next()) {
	                return rs.getInt(1);
	            }
	        }
	    } catch (SQLException e) {

	    }
	    return null;
		
		
	}

	@Override
	public boolean doesGenreExist(String arg0) {
		
		String sql = "select * from genres where name = ?";
		try(PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setString(1, arg0);
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next(); // true ako postoji bar jedan red
	        }
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<Integer> getAllGenreIds() {
		List<Integer> res = new ArrayList<>();
		
		String sql = "select GenreId from Genres";
		
		try(PreparedStatement ps = conn.prepareStatement(sql)) {
			
			
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				res.add(rs.getInt(1));
			}
			return res;
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

		return res;
	}

	@Override
	public Integer getGenreId(String arg0) {
		String sql = "select GenreId from genres where name = ?";
		try(PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setString(1, arg0);
	        try (ResultSet rs = ps.executeQuery()) {
	        	if (rs.next()) {
	                return rs.getInt(1); 
	            }
	        }
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null;
	}

	@Override
	public Integer removeGenre(Integer arg0) {
		
		String sql = "delete from genres where GenreId = ?";
		try(PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setInt(1, arg0);
			int affected = ps.executeUpdate();
	        if (affected > 0) {
	            return arg0; // uspešno obrisan
	        }
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null;
	}

	@Override
	public Integer updateGenre(Integer arg0, String arg1) {
		String sql = "UPDATE Genres SET Name = ? WHERE GenreId = ?";
		try(PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setInt(2, arg0);
			ps.setString(1, arg1);
			int affected = ps.executeUpdate();
	        if (affected > 0) {
	            return arg0; 
	        }
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

}
