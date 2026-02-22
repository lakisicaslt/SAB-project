package rs.ac.bg.etf.sab.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import rs.ac.bg.etf.sab.operations.TagsOperations;

public class ml210070_TagsOperations implements TagsOperations {

	@Override
	public Integer addTag(Integer arg0, String arg1) {
		Connection conn = DB.getinstance().getConnection();

	    // 1) Proveri da li film postoji
	    try (PreparedStatement ps = conn.prepareStatement("SELECT 1 FROM Movies WHERE MovieId = ?")) {
	        ps.setInt(1, arg0);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (!rs.next()) return null; // film ne postoji
	        }
	    } catch (SQLException e) {
	        return null;
	    }

	    Integer tagId = null;

	    // 2) Proveri da li tag postoji
	    try (PreparedStatement ps = conn.prepareStatement("SELECT TagId FROM Tags WHERE Name = ?")) {
	        ps.setString(1, arg1);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) {
	                tagId = rs.getInt(1);
	            }
	        }
	    } catch (SQLException e) {
	        return null;
	    }

	    // 2a) Ako ne postoji, ubaci ga i uzmi novi TagId
	    if (tagId == null) {
	        String insertTag = "INSERT INTO Tags(Name) VALUES(?)";
	        try (PreparedStatement ps = conn.prepareStatement(insertTag, Statement.RETURN_GENERATED_KEYS)) {
	            ps.setString(1, arg1);
	            int affected = ps.executeUpdate();
	            if (affected == 0) return null;
	            try (ResultSet rs = ps.getGeneratedKeys()) {
	                if (rs.next()) {
	                    tagId = rs.getInt(1);
	                }
	            }
	        } catch (SQLException e) {
	            return null;
	        }
	    }

	    // 3) Proveri da li već postoji par (movieId, tagId)
	    try (PreparedStatement ps = conn.prepareStatement(
	            "SELECT 1 FROM MovieTag WHERE MovieId = ? AND TagId = ?")) {
	        ps.setInt(1, arg0);
	        ps.setInt(2, tagId);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (rs.next()) return null; // već postoji
	        }
	    } catch (SQLException e) {
	        return null;
	    }

	    // 4) Ubaci par (movieId, tagId)
	    try (PreparedStatement ps = conn.prepareStatement(
	            "INSERT INTO MovieTag(MovieId, TagId) VALUES(?, ?)")) {
	        ps.setInt(1, arg0);
	        ps.setInt(2, tagId);
	        if (ps.executeUpdate() > 0) {
	            return arg0; // uspešno dodato
	        }
	    } catch (SQLException e) {
	        return null;
	    }

	    return null;
	}

	@Override
	public List<String> getAllTags() {
		Connection conn = DB.getinstance().getConnection();
	    String query = "SELECT Name FROM Tags ORDER BY Name";
	    List<String> lista = new ArrayList<>();

	    try (PreparedStatement ps = conn.prepareStatement(query);
	         ResultSet rs = ps.executeQuery()) {
	        while (rs.next()) {
	            lista.add(rs.getString(1)); // ili rs.getString("Name")
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return lista; // ne null
	}

	@Override
	public List<Integer> getMovieIdsByTag(String arg0) {
		Connection conn = DB.getinstance().getConnection();
	    String sql =
	        "SELECT mt.MovieId " +
	        "FROM MovieTag mt " +
	        "JOIN Tags t ON t.TagId = mt.TagId " +
	        "WHERE t.Name = ? " +
	        "ORDER BY mt.MovieId";

	    List<Integer> ret = new ArrayList<>();
	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setString(1, arg0);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) ret.add(rs.getInt(1));
	        }
	    } catch (SQLException e) {  }
	    return ret;
	}

	@Override
	public List<String> getTagsForMovie(Integer arg0) {
		Connection conn = DB.getinstance().getConnection();
	    String query =
	        "SELECT t.Name " +
	        "FROM MovieTag mt " +
	        "JOIN Tags t ON t.TagId = mt.TagId " +
	        "WHERE mt.MovieId = ? " +
	        "ORDER BY t.Name";

	    List<String> lista = new ArrayList<>();

	    try (PreparedStatement ps = conn.prepareStatement(query)) {
	        ps.setInt(1, arg0);
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                lista.add(rs.getString(1)); // ili "Name"
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return lista; // ne null
	}

	@Override
	public boolean hasTag(Integer arg0, String arg1) {
		Connection conn = DB.getinstance().getConnection();
	    String sql =
	        "SELECT 1 " +
	        "FROM MovieTag mt " +
	        "JOIN Tags t ON t.TagId = mt.TagId " +
	        "WHERE mt.MovieId = ? AND t.Name = ?";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, arg0);
	        ps.setString(2, arg1);
	        try (ResultSet rs = ps.executeQuery()) {
	            return rs.next();
	        }
	    } catch (SQLException e) { return false; }
	}

	@Override
	public int removeAllTagsForMovie(Integer arg0) {
		Connection conn = DB.getinstance().getConnection();
	    String sql = "DELETE FROM MovieTag WHERE MovieId = ?";

	    try (PreparedStatement ps = conn.prepareStatement(sql)) {
	        ps.setInt(1, arg0);

	        int affected = ps.executeUpdate();
	        return affected;
	    } catch (SQLException e) {
	        return 0;
	    }
	}

	@Override
	public Integer removeTag(Integer arg0, String arg1) {
		Connection conn = DB.getinstance().getConnection();

	    // 1) prvo pronađi TagId za dati tag
	    String findTagSql = "SELECT TagId FROM Tags WHERE Name = ?";
	    try (PreparedStatement ps = conn.prepareStatement(findTagSql)) {
	        ps.setString(1, arg1);
	        try (ResultSet rs = ps.executeQuery()) {
	            if (!rs.next()) {
	                return null; // tag ne postoji uopšte
	            }
	            int tagId = rs.getInt(1);

	            // 2) pokušaj da obrišeš vezu (movieId, tagId)
	            String deleteSql = "DELETE FROM MovieTag WHERE MovieId = ? AND TagId = ?";
	            try (PreparedStatement ps2 = conn.prepareStatement(deleteSql)) {
	                ps2.setInt(1, arg0);
	                ps2.setInt(2, tagId);

	                int affected = ps2.executeUpdate();
	                if (affected > 0) {
	                    return arg0; // uspešno obrisano
	                } else {
	                    return null; // veza (movieId, tag) nije postojala
	                }
	            }
	        }
	    } catch (SQLException e) {
	        return null;
	    }
	}

}
