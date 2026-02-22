package rs.ac.bg.etf.sab.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {
	
	private static final String username = "sa";
    private static final String password = "Test123!";
    private static final String database = "SAB_Filmovi";
    private static final int port = 1433;
    private static final String server = "localhost";
    private Connection connection;
    String connectionUrl = "jdbc:sqlserver://"+server+":"+port+";encrypt=true;databaseName="+database+";encrypt=true;trustServerCertificate=true;";
    
    private DB() {
    	try {
			connection = DriverManager.getConnection(connectionUrl, username, password);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
    private static DB db = null;
    public static DB getinstance() {
    	if(db == null) {
    		db = new DB();
    		
    	}
    	return db;
    }
	public Connection getConnection() {
		return connection;
	}
    
    

}
