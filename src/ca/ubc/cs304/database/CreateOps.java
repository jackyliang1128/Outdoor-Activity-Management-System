package ca.ubc.cs304.database;

import ca.ubc.cs304.model.*;
import reference.util.PrintablePreparedStatement;

import java.sql.*;

public class CreateOps extends InsertOps {

    private static final String EXCEPTION_TAG = "[EXCEPTION]";

    public CreateOps(Connection connection) {
        super(connection);
        dropAllTables();
        databaseSetup();
    }

    private void dropAllTables() {
        String[] tableNames = {
                "SleepsAt",
                "Has",
                "Camera",
                "Hiked_Trail",
                "Review",
                "Trail_USP",
                "Trail",
                "LengthElevationTime",
                "Takes",
                "Photographer",
                "Camper",
                "Photo_Of",
                "Weather_Info",
                "IsAt",
                "TempHumidity_Location",
                "Location"
        };

        try {
            for (String tableName : tableNames) {
                String dropQuery = "DROP TABLE " + tableName + " CASCADE CONSTRAINTS";
                try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                        connection.prepareStatement(dropQuery), dropQuery, false)) {
                    ps.executeUpdate();
                    ps.close();
                    System.out.println("Dropped table: " + tableName);
                } catch (SQLException e) {
                    System.out.println(EXCEPTION_TAG + " Failed to drop table " + tableName + ": " + e.getMessage());
                }
            }
        } catch (Exception e) {
            System.out.println(EXCEPTION_TAG + " Unexpected error: " + e.getMessage());
        }
    }

    private void databaseSetup() {
        try {
            locationSetup();
            tempHumidityLocationSetup();
            isAtSetup();
            weatherInfoSetup();
            photoOfSetup();
            camperSetup();
            photographerSetup();
            takesSetup();
            lengthElevationTimeSetup();
            trailSetup();
            trailUSPSetup();
            reviewSetup();
            hikedTrailSetup();
            cameraSetup();
            hasSetup();
            sleepsAtSetup();

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    private void locationSetup() throws SQLException {
        String query = "CREATE TABLE Location (" +
                "Latitude FLOAT, " +
                "Longitude FLOAT, " +
                "Name VARCHAR2(20) UNIQUE, " +
                "PRIMARY KEY (Latitude, Longitude)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();
    }

    private void tempHumidityLocationSetup() throws SQLException {
        String query = "CREATE TABLE TempHumidity_Location (" +
                "Temp FLOAT, " +
                "Humidity INT, " +
                "Latitude FLOAT, " +
                "PRIMARY KEY (Temp, Humidity)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

    private void isAtSetup() throws SQLException {
        String query = "CREATE TABLE IsAt (" +
                "TrailID INT, " +
                "Latitude FLOAT, " +
                "Longitude FLOAT, " +
                "PRIMARY KEY (TrailID), " +
                "FOREIGN KEY (Latitude, Longitude) REFERENCES Location(Latitude, Longitude)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

    private void weatherInfoSetup() throws SQLException {
        String query = "CREATE TABLE Weather_Info (" +
                "WeatherID INT PRIMARY KEY, " +
                "Longitude FLOAT, " +
                "Temp FLOAT, " +
                "Humidity INT, " +
                "Time_Stamp DATE, " +
                "FOREIGN KEY (Temp, Humidity) REFERENCES TempHumidity_Location(Temp, Humidity)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

    private void photoOfSetup() throws SQLException {
        String query = "CREATE TABLE Photo_Of (" +
                "Latitude FLOAT, " +
                "Longitude FLOAT, " +
                "PhotoID INT PRIMARY KEY, " +
                "ResX INT, " +
                "ResY INT, " +
                "ISO INT, " +
                "f_value FLOAT, " +
                "UploadDate DATE, " +
                "FOREIGN KEY (Latitude, Longitude) REFERENCES Location(Latitude, Longitude)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

    private void camperSetup() throws SQLException {
        String query = "CREATE TABLE Camper (" +
                "CamperID INTEGER PRIMARY KEY, " +
                "Name VARCHAR2(50) NOT NULL UNIQUE, " +
                "TentType VARCHAR2(30), " +
                "TrailHiked INTEGER, " +
                "DistanceHiked FLOAT, " +
                "PhoneNumber VARCHAR2(15)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

    private void photographerSetup() throws SQLException {
        String query = "CREATE TABLE Photographer (" +
                "PhotographerID INTEGER PRIMARY KEY, " +
                "Name VARCHAR2(50) NOT NULL UNIQUE, " +
                "Experience VARCHAR2(20), " +
                "TrailHiked INTEGER, " +
                "DistanceHiked FLOAT, " +
                "PhoneNumber VARCHAR2(15)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

    private void takesSetup() throws SQLException {
        String query = "CREATE TABLE Takes (" +
                "PhotographerID INT, " +
                "PhotoID INT NOT NULL, " +
                "PRIMARY KEY (PhotographerID, PhotoID), " +
                "FOREIGN KEY (PhotographerID) REFERENCES Photographer(PhotographerID), " +
                "FOREIGN KEY (PhotoID) REFERENCES Photo_Of(PhotoID)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

    private void lengthElevationTimeSetup() throws SQLException {
        String query = "CREATE TABLE LengthElevationTime (" +
                "Length INT NOT NULL, " +
                "Elevation INT NOT NULL, " +
                "EstimatedTime DATE NOT NULL, " +
                "PRIMARY KEY (Length, Elevation)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

    private void trailSetup() throws SQLException {
        String query = "CREATE TABLE Trail (" +
                "TrailID INT NOT NULL, " +
                "Name VARCHAR2(20) NOT NULL, " +
                "Length INT NOT NULL, " +
                "Elevation INT NOT NULL, " +
                "Difficulty INT, " +
                "PRIMARY KEY (TrailID), " +
                "UNIQUE (Name), " +
                "FOREIGN KEY (Length, Elevation) REFERENCES LengthElevationTime(Length, Elevation)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

//        Trail trail1 = new Trail(1, "Eagle Bluff", 5, 200, 2);
//        insertTrail(trail1);

    }

    private void trailUSPSetup() throws SQLException {
        String query = "CREATE TABLE Trail_USP (" +
                "TrailID INT NOT NULL, " +
                "TagName VARCHAR2(20) NOT NULL, " +
                "Description VARCHAR2(50) NOT NULL, " +
                "PRIMARY KEY (TrailID, TagName), " +
                "FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

    private void reviewSetup() throws SQLException {
        String query = "CREATE TABLE Review (" +
                "ReviewID INT PRIMARY KEY, " +
                "Title VARCHAR2(20), " +
                "Body VARCHAR2(500), " +
                "CamperID INT NOT NULL, " +
                "Timestamp TIMESTAMP NOT NULL, " +
                "TrailID INT NOT NULL, " +
                "Score INT, " +
                "UNIQUE (CamperID, TrailID, Timestamp), " +
                "FOREIGN KEY (CamperID) REFERENCES Camper(CamperID), " +
                "FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

    private void hikedTrailSetup() throws SQLException {
        String query = "CREATE TABLE Hiked_Trail (" +
                "CamperID INT NOT NULL, " +
                "TrailID INT NOT NULL, " +
                "TimeTaken DATE NOT NULL, " +
                "PRIMARY KEY (CamperID, TrailID, TimeTaken), " +
                "FOREIGN KEY (CamperID) REFERENCES Camper(CamperID), " +
                "FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

    private void cameraSetup() throws SQLException {
        String query = "CREATE TABLE Camera (" +
                "CameraID INTEGER PRIMARY KEY, " +
                "Brand VARCHAR2(30) NOT NULL, " +
                "Model VARCHAR2(50) NOT NULL, " +
                "Resolution VARCHAR2(20), " +
                "UNIQUE (Brand, Model)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

    private void hasSetup() throws SQLException {
        String query = "CREATE TABLE Has (" +
                "PhotographerID INTEGER, " +
                "CameraID INTEGER, " +
                "PurchaseDate DATE NOT NULL, " +
                "PRIMARY KEY (PhotographerID, CameraID), " +
                "FOREIGN KEY (PhotographerID) REFERENCES Photographer(PhotographerID), " +
                "FOREIGN KEY (CameraID) REFERENCES Camera(CameraID)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

    private void sleepsAtSetup() throws SQLException {
        String query = "CREATE TABLE SleepsAt (" +
                "CamperID INTEGER, " +
                "Latitude FLOAT, " +
                "Longitude FLOAT, " +
                "CheckInDate DATE, " +
                "CheckOutDate DATE, " +
                "PRIMARY KEY (CamperID, Latitude, Longitude, CheckInDate), " +
                "FOREIGN KEY (CamperID) REFERENCES Camper(CamperID), " +
                "FOREIGN KEY (Latitude, Longitude) REFERENCES Location(Latitude, Longitude), " +
                "CHECK (CheckOutDate >= CheckInDate)" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

    }

}
