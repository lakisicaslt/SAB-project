package rs.ac.bg.etf.sab.student;

import java.sql.*;

import rs.ac.bg.etf.sab.operations.GeneralOperations;

public class ml210070_GeneralOperations implements GeneralOperations {

	@Override
	public void eraseAll() {

        Connection conn = DB.getinstance().getConnection();
        boolean oldAuto = true;
        try (Statement st = conn.createStatement()) {
            oldAuto = conn.getAutoCommit();
            conn.setAutoCommit(false);


            st.executeUpdate("DISABLE TRIGGER ALL ON dbo.Ratings");
            st.executeUpdate("DISABLE TRIGGER ALL ON dbo.Watchlist");
            st.executeUpdate("DISABLE TRIGGER ALL ON dbo.MovieTag");
            st.executeUpdate("DISABLE TRIGGER ALL ON dbo.MovieGenre");
            st.executeUpdate("DISABLE TRIGGER ALL ON dbo.UserRewardLog");
            st.executeUpdate("DISABLE TRIGGER ALL ON dbo.Tags");
            st.executeUpdate("DISABLE TRIGGER ALL ON dbo.Genres");
            st.executeUpdate("DISABLE TRIGGER ALL ON dbo.Movies");
            st.executeUpdate("DISABLE TRIGGER ALL ON dbo.Users");


            st.executeUpdate("DELETE FROM dbo.Ratings");
            st.executeUpdate("DELETE FROM dbo.Watchlist");
            st.executeUpdate("DELETE FROM dbo.MovieTag");
            st.executeUpdate("DELETE FROM dbo.MovieGenre");
            st.executeUpdate("DELETE FROM dbo.UserRewardLog");
            st.executeUpdate("DELETE FROM dbo.Tags");
            st.executeUpdate("DELETE FROM dbo.Genres");
            st.executeUpdate("DELETE FROM dbo.Movies");
            st.executeUpdate("DELETE FROM dbo.Users");


            st.executeUpdate("DBCC CHECKIDENT ('dbo.Users',  RESEED, 0)");
            st.executeUpdate("DBCC CHECKIDENT ('dbo.Movies', RESEED, 0)");
            st.executeUpdate("DBCC CHECKIDENT ('dbo.Genres', RESEED, 0)");
            st.executeUpdate("DBCC CHECKIDENT ('dbo.Tags',   RESEED, 0)");


            st.executeUpdate("ENABLE TRIGGER ALL ON dbo.Ratings");
            st.executeUpdate("ENABLE TRIGGER ALL ON dbo.Watchlist");
            st.executeUpdate("ENABLE TRIGGER ALL ON dbo.MovieTag");
            st.executeUpdate("ENABLE TRIGGER ALL ON dbo.MovieGenre");
            st.executeUpdate("ENABLE TRIGGER ALL ON dbo.UserRewardLog");
            st.executeUpdate("ENABLE TRIGGER ALL ON dbo.Tags");
            st.executeUpdate("ENABLE TRIGGER ALL ON dbo.Genres");
            st.executeUpdate("ENABLE TRIGGER ALL ON dbo.Movies");
            st.executeUpdate("ENABLE TRIGGER ALL ON dbo.Users");

            conn.commit();
        } catch (SQLException e) {
            try {
                conn.rollback();
            } catch (SQLException ignore) {
            }

        } finally {
            try {
                conn.setAutoCommit(oldAuto);
            } catch (SQLException ignore) {
            }
        }
    }
	
	

}
