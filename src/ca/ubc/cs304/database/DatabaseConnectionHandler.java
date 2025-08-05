package ca.ubc.cs304.database;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import ca.ubc.cs304.model.*;
import reference.util.PrintablePreparedStatement;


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


	// set up the database based on databaseSetup.sql
	// public void databaseSetup() {

	// 	try {
	// 		// cameraSetup();
	// 		// camperSetup();
	// 		// hasSetup();
	// 		// hikedTrailSetup();
	// 		// isAtSetup();
	// 		// lengthElevationTimeSetup();
	// 		// locationSetup();
	// 		// photographerSetup();
	// 		// photoOfSetup();
	// 		// reviewSetup();
	// 		// sleepsAtSetup();
	// 		// takesSetup();
	// 		// tempHumidityLocationSetup();
	// 		trailSetup();
	// 		// weatherInfoSetup();

	// 	} catch (SQLException e) {
	// 		System.out.println(EXCEPTION_TAG + " " + e.getMessage());
	// 	}

	// }

	// private void trailSetup() throws SQLException {
	// 	String query = "CREATE TABLE Trail (" +
	// 			"TrailID INT NOT NULL, " +
	// 			"Name VARCHAR2(20) NOT NULL, " +
	// 			"Length INT NOT NULL, " +
	// 			"Elevation INT NOT NULL, " +
	// 			"Difficulty INT, " +
	// 			"PRIMARY KEY (TrailID), " +
	// 			"UNIQUE (Name), " +
	// 			"FOREIGN KEY (Length, Elevation) REFERENCES LengthElevationTime(Length, Elevation)" +
	// 			")";
	// 	PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query, false);
	// 	ps.executeUpdate();
	// 	ps.close();

	// 	Trail trail1 = new Trail(1, "Eagle Bluff", 5, 200, 2);
	// 	insertTrail(trail1);
	// }
}
