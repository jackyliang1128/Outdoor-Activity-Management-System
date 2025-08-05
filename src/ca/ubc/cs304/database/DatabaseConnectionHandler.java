package ca.ubc.cs304.database;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnectionHandler {

	private static final String ORACLE_URL = "jdbc:oracle:thin:@localhost:1522:stu";

	protected Connection connection = null;

	public DatabaseConnectionHandler() {
		try {
			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());

		} catch (SQLException e) {
			System.out.println("[EXCEPTION] Failed to register Oracle JDBC driver: " + e.getMessage());
		}
	}

	public Connection getConnection() {
		return connection;
	}

	public void close() {
		try {
			if (connection != null) {
				connection.close();
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}


	public boolean login(String username, String password) {
		try {
			if (connection != null) {
				connection.close();
			}

			connection = DriverManager.getConnection(ORACLE_URL, username, password);
			connection.setAutoCommit(false);

			System.out.println("\nConnected to Oracle!");
			return true;
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			return false;
		}
	}

	public void databaseSetup() {}
}
