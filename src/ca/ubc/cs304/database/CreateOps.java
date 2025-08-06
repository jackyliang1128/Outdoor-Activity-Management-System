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
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        Location l1 = new Location(49.2827f, -123.1207f, "Vancouver");
        Location l2 = new Location(49.25f, -123.1f, "Stanley Park");
        Location l3 = new Location(49.295f, -123.135f, "Grouse Mtn Base");
        Location l4 = new Location(49.31f, -123.1f, "Capilano River");
        Location l5 = new Location(49.24f, -123.15f, "UBC Forest");

        insertLocation(l1);
        insertLocation(l2);
        insertLocation(l3);
        insertLocation(l4);
        insertLocation(l5);
    }

    private void tempHumidityLocationSetup() throws SQLException {
        String query = "CREATE TABLE TempHumidity_Location (" +
                "Temp FLOAT, " +
                "Humidity INT, " +
                "Latitude FLOAT, " +
                "PRIMARY KEY (Temp, Humidity)" +
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        TempHumidityLocation tml1 = new TempHumidityLocation(22.5f, 60, 49.2827f);
        TempHumidityLocation tml2 = new TempHumidityLocation(20.0f, 70, 49.25f);
        TempHumidityLocation tml3 = new TempHumidityLocation(18.7f, 65, 49.295f);
        TempHumidityLocation tml4 = new TempHumidityLocation(15.3f, 80, 49.31f);
        TempHumidityLocation tml5 = new TempHumidityLocation(25.1f, 55, 49.24f);

        insertTempHumidityLocation(tml1);
        insertTempHumidityLocation(tml2);
        insertTempHumidityLocation(tml3);
        insertTempHumidityLocation(tml4);
        insertTempHumidityLocation(tml5);
    }

    private void isAtSetup() throws SQLException {
        String query = "CREATE TABLE IsAt (" +
                "TrailID INT, " +
                "Latitude FLOAT, " +
                "Longitude FLOAT, " +
                "PRIMARY KEY (TrailID), " +
                "FOREIGN KEY (Latitude, Longitude) REFERENCES Location(Latitude, Longitude)" +
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        IsAt ia1 = new IsAt(1, 49.2827f, -123.1207f);
        IsAt ia2 = new IsAt(2, 49.25f, -123.1f);
        IsAt ia3 = new IsAt(3, 49.295f, -123.135f);
        IsAt ia4 = new IsAt(4, 49.31f, -123.1f);
        IsAt ia5 = new IsAt(5, 49.24f, -123.15f);

        insertIsAt(ia1);
        insertIsAt(ia2);
        insertIsAt(ia3);
        insertIsAt(ia4);
        insertIsAt(ia5);
    }

    private void weatherInfoSetup() throws SQLException {
        String query = "CREATE TABLE Weather_Info (" +
                "WeatherID INT PRIMARY KEY, " +
                "Longitude FLOAT, " +
                "Temp FLOAT, " +
                "Humidity INT, " +
                "TimeAt DATE, " +
                "FOREIGN KEY (Temp, Humidity) REFERENCES TempHumidity_Location(Temp, Humidity)" +
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        WeatherInfo wi1 = new WeatherInfo(1, -123.1207f, 22.5f, 60, java.sql.Date.valueOf("2025-08-05"));
        WeatherInfo wi2 = new WeatherInfo(2, -123.1f, 20.0f, 70, java.sql.Date.valueOf("2025-07-05"));
        WeatherInfo wi3 = new WeatherInfo(3, -123.135f, 18.7f, 65, java.sql.Date.valueOf("2025-06-05"));
        WeatherInfo wi4 = new WeatherInfo(4, -123.1f, 15.3f, 80, java.sql.Date.valueOf("2025-05-05"));
        WeatherInfo wi5 = new WeatherInfo(5, -123.15f, 25.1f, 55, java.sql.Date.valueOf("2025-04-05"));

        insertWeatherInfo(wi1);
        insertWeatherInfo(wi2);
        insertWeatherInfo(wi3);
        insertWeatherInfo(wi4);
        insertWeatherInfo(wi5);
    }

    private void photoOfSetup() throws SQLException {
        String query = "CREATE TABLE Photo_Of (" +
                "PhotoID INT PRIMARY KEY, " +
                "Latitude FLOAT, " +
                "Longitude FLOAT, " +
                "ResX INT, " +
                "ResY INT, " +
                "ISO INT, " +
                "f_value FLOAT, " +
                "UploadDate DATE, " +
                "FOREIGN KEY (Latitude, Longitude) REFERENCES Location(Latitude, Longitude)" +
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        PhotoOf po1 = new PhotoOf(1, 49.2827f, -123.1207f, 1920, 1080, 200, 2.8f, java.sql.Date.valueOf("2025-08-05"));
        PhotoOf po2 = new PhotoOf(2, 49.25f, -123.1f, 2560, 1440, 400, 3.5f, java.sql.Date.valueOf("2025-07-05"));
        PhotoOf po3 = new PhotoOf(3, 49.295f, -123.135f, 3840, 2160, 100, 4.0f, java.sql.Date.valueOf("2025-06-05"));
        PhotoOf po4 = new PhotoOf(4, 49.31f, -123.1f, 1920, 1080, 800, 1.8f, java.sql.Date.valueOf("2025-05-05"));
        PhotoOf po5 = new PhotoOf(5, 49.24f, -123.15f, 1280, 720, 1600, 2.2f, java.sql.Date.valueOf("2025-04-05"));

        insertPhotoOf(po1);
        insertPhotoOf(po2);
        insertPhotoOf(po3);
        insertPhotoOf(po4);
        insertPhotoOf(po5);
    }

    private void camperSetup() throws SQLException {
        String query = "CREATE TABLE Camper (" +
                "CamperID INTEGER PRIMARY KEY, " +
                "Name VARCHAR2(50) NOT NULL UNIQUE, " +
                "TentType VARCHAR2(30), " +
                "TrailHiked INTEGER, " +
                "DistanceHiked FLOAT, " +
                "PhoneNumber VARCHAR2(15)" +
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        Camper c1 = new Camper(1, "Steve Adams", "Backpacking", 5, 24.0f, "555-1111");
        Camper c2 = new Camper(2, "Karen White", "Family", 3, 12.6f, "555-2222");
        Camper c3 = new Camper(3, "Paul Brown", "Ultralight", 6, 29.4f, "555-3333");
        Camper c4 = new Camper(4, "Diana Taylor", "Car Camping", 4, 15.2f, "555-4444");
        Camper c5 = new Camper(5, "Mark Johnson", "Mountaineering", 7, 38.1f, "555-5555");


        insertCamper(c1);
        insertCamper(c2);
        insertCamper(c3);
        insertCamper(c4);
        insertCamper(c5);
    }

    private void photographerSetup() throws SQLException {
        String query = "CREATE TABLE Photographer (" +
                "PhotographerID INTEGER PRIMARY KEY, " +
                "Name VARCHAR2(50) NOT NULL UNIQUE, " +
                "Experience VARCHAR2(20), " +
                "TrailHiked INTEGER, " +
                "DistanceHiked FLOAT, " +
                "PhoneNumber VARCHAR2(15)" +
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        Photographer p1 = new Photographer(1, "Alex Thompson", "Professional", 8, 42.5f, "555-1234");
        Photographer p2 = new Photographer(2, "Maria Rodriguez", "Advanced", 6, 31.2f, "555-5678");
        Photographer p3 = new Photographer(3, "David Kim", "Intermediate", 4, 19.0f, "555-9012");
        Photographer p4 = new Photographer(4, "Jennifer Liu", "Professional", 10, 55.7f, "555-3456");
        Photographer p5 = new Photographer(5, "Tom Mitchell", "Beginner", 2, 7.3f, "555-7890");

        insertPhotographer(p1);
        insertPhotographer(p2);
        insertPhotographer(p3);
        insertPhotographer(p4);
        insertPhotographer(p5);
    }

    private void takesSetup() throws SQLException {
        String query = "CREATE TABLE Takes (" +
                "PhotographerID INT, " +
                "PhotoID INT NOT NULL, " +
                "PRIMARY KEY (PhotographerID, PhotoID), " +
                "FOREIGN KEY (PhotographerID) REFERENCES Photographer(PhotographerID), " +
                "FOREIGN KEY (PhotoID) REFERENCES Photo_Of(PhotoID)" +
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        Takes t1 = new Takes(1, 1);
        Takes t2 = new Takes(2, 2);
        Takes t3 = new Takes(3, 3);
        Takes t4 = new Takes(4, 4);
        Takes t5 = new Takes(5, 5);

        insertTakes(t1);
        insertTakes(t2);
        insertTakes(t3);
        insertTakes(t4);
        insertTakes(t5);
    }

    private void lengthElevationTimeSetup() throws SQLException {
        String query = "CREATE TABLE LengthElevationTime (" +
                "Length INT NOT NULL, " +
                "Elevation INT NOT NULL, " +
                "EstimatedTime INT NOT NULL, " +
                "PRIMARY KEY (Length, Elevation)" +
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        LengthElevationTime let1 = new LengthElevationTime(5, 200, 90);
        LengthElevationTime let2 = new LengthElevationTime(10, 500, 180);
        LengthElevationTime let3 = new LengthElevationTime(8, 300, 120);
        LengthElevationTime let4 = new LengthElevationTime(12, 800, 270);
        LengthElevationTime let5 = new LengthElevationTime(4, 100, 60);

        insertLengthElevationTime(let1);
        insertLengthElevationTime(let2);
        insertLengthElevationTime(let3);
        insertLengthElevationTime(let4);
        insertLengthElevationTime(let5);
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
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        Trail trail1 = new Trail(1, "Eagle Bluff", 5, 200, 2);
        Trail trail2 = new Trail(2, "Mystic Falls", 10, 500, 4);
        Trail trail3 = new Trail(3, "Pine Loop", 8, 300, 3);
        Trail trail4 = new Trail(4, "Summit Peak", 12, 800, 5);
        Trail trail5 = new Trail(5, "Creekside", 4, 100, 1);

        insertTrail(trail1);
        insertTrail(trail2);
        insertTrail(trail3);
        insertTrail(trail4);
        insertTrail(trail5);
    }

    private void trailUSPSetup() throws SQLException {
        String query = "CREATE TABLE Trail_USP (" +
                "TrailID INT NOT NULL, " +
                "TagName VARCHAR2(20) NOT NULL, " +
                "Description VARCHAR2(50) NOT NULL, " +
                "PRIMARY KEY (TrailID, TagName), " +
                "FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)" +
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        TrailUSP tusp1 = new TrailUSP("Beautiful viewpoints", "Scenic", 1);
        TrailUSP tusp2 = new TrailUSP("Has a waterfall nearby", "Waterfall", 2);
        TrailUSP tusp3 = new TrailUSP("Suitable for all ages", "FamilyFriendly", 3);
        TrailUSP tusp4 = new TrailUSP("Steep and rocky terrain", "Challenging", 4);
        TrailUSP tusp5 = new TrailUSP("Good for animal sightings", "Wildlife", 5);

        insertTrailUSP(tusp1);
        insertTrailUSP(tusp2);
        insertTrailUSP(tusp3);
        insertTrailUSP(tusp4);
        insertTrailUSP(tusp5);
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
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        Review r1 = new Review(1, "Great hike", "I loved the scenery!", 1, Timestamp.valueOf("2025-08-05 14:30:00"), 1,
                5);
        Review r2 = new Review(2, "Too hard", "Very steep trail.", 2, Timestamp.valueOf("2025-07-23 10:15:00"), 4, 3);
        Review r3 = new Review(3, "Peaceful", "Quiet and relaxing.", 3, Timestamp.valueOf("2025-07-22 08:45:00"), 3, 4);
        Review r4 = new Review(4, "Fun!", "Good for kids and family.", 4, Timestamp.valueOf("2025-07-21 11:30:00"), 5,
                5);
        Review r5 = new Review(5, "Wet trail", "Lots of mud from waterfall.", 5,
                Timestamp.valueOf("2025-07-20 14:00:00"), 2, 3);

        insertReview(r1);
        insertReview(r2);
        insertReview(r3);
        insertReview(r4);
        insertReview(r5);
    }

    private void hikedTrailSetup() throws SQLException {
        String query = "CREATE TABLE Hiked_Trail (" +
                "CamperID INT NOT NULL, " +
                "TrailID INT NOT NULL, " +
                "TimeTaken FLOAT NOT NULL, " +
                "PRIMARY KEY (CamperID, TrailID, TimeTaken), " +
                "FOREIGN KEY (CamperID) REFERENCES Camper(CamperID), " +
                "FOREIGN KEY (TrailID) REFERENCES Trail(TrailID)" +
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        HikedTrail ht1 = new HikedTrail(1, 1, 80);
        HikedTrail ht2 = new HikedTrail(2, 4, 285);
        HikedTrail ht3 = new HikedTrail(3, 3, 130);
        HikedTrail ht4 = new HikedTrail(4, 5, 60);
        HikedTrail ht5 = new HikedTrail(5, 2, 190);

        insertHikedTrail(ht1);
        insertHikedTrail(ht2);
        insertHikedTrail(ht3);
        insertHikedTrail(ht4);
        insertHikedTrail(ht5);
    }

    private void cameraSetup() throws SQLException {
        String query = "CREATE TABLE Camera (" +
                "CameraID INTEGER PRIMARY KEY, " +
                "Brand VARCHAR2(30) NOT NULL, " +
                "Model VARCHAR2(50) NOT NULL, " +
                "Resolution VARCHAR2(20), " +
                "UNIQUE (Brand, Model)" +
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        Camera c1 = new Camera(1, "Canon", "EOS R5", "45MP");
        Camera c2 = new Camera(2, "Nikon", "D850", "45.7MP");
        Camera c3 = new Camera(3, "Sony", "A7R IV", "61MP");
        Camera c4 = new Camera(4, "Fujifilm", "X-T4", "26.1MP");
        Camera c5 = new Camera(5, "Canon", "EOS 5D Mark IV", "30.4MP");

        insertCamera(c1);
        insertCamera(c2);
        insertCamera(c3);
        insertCamera(c4);
        insertCamera(c5);
    }

    private void hasSetup() throws SQLException {
        String query = "CREATE TABLE Has (" +
                "PhotographerID INTEGER, " +
                "CameraID INTEGER, " +
                "PurchaseDate DATE NOT NULL, " +
                "PRIMARY KEY (PhotographerID, CameraID), " +
                "FOREIGN KEY (PhotographerID) REFERENCES Photographer(PhotographerID), " +
                "FOREIGN KEY (CameraID) REFERENCES Camera(CameraID)" +
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        Has h1 = new Has(1, 1, Date.valueOf("2023-03-15"));
        Has h2 = new Has(2, 2, Date.valueOf("2023-05-20"));
        Has h3 = new Has(3, 3, Date.valueOf("2023-01-10"));
        Has h4 = new Has(4, 4, Date.valueOf("2023-07-05"));
        Has h5 = new Has(5, 5, Date.valueOf("2023-09-12"));

        insertHas(h1);
        insertHas(h2);
        insertHas(h3);
        insertHas(h4);
        insertHas(h5);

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
                "ON DELETE CASCADE" +
                ")";

        PrintablePreparedStatement ps = new PrintablePreparedStatement(connection.prepareStatement(query), query,
                false);
        ps.executeUpdate();
        ps.close();

        SleepsAt sa1 = new SleepsAt(1, 49.31f, -123.1f, Date.valueOf("2024-07-10"), Date.valueOf("2024-07-13"));
        SleepsAt sa2 = new SleepsAt(2, 49.24f, -123.15f, Date.valueOf("2024-07-12"), Date.valueOf("2024-07-19"));
        SleepsAt sa3 = new SleepsAt(3, 49.2827f, -123.1207f, Date.valueOf("2024-07-08"), Date.valueOf("2024-07-10"));
        SleepsAt sa4 = new SleepsAt(4, 49.25f, -123.1f, Date.valueOf("2024-07-15"), Date.valueOf("2024-07-20"));
        SleepsAt sa5 = new SleepsAt(5, 49.295f, -123.135f, Date.valueOf("2024-07-18"), Date.valueOf("2024-07-22"));

        insertSleepsAt(sa1);
        insertSleepsAt(sa2);
        insertSleepsAt(sa3);
        insertSleepsAt(sa4);
        insertSleepsAt(sa5);
    }

}
