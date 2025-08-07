package ca.ubc.cs304.database;

// import ca.ubc.cs304.model.*;
// import reference.util.PrintablePreparedStatement;

import java.sql.*;

import javax.swing.table.DefaultTableModel;


public class LoadOps extends DatabaseConnectionHandler {
    private static final String EXCEPTION_TAG = "[EXCEPTION]";

    public LoadOps(Connection connection) {
        super();
        this.connection = connection;
    }

    public void loadTrails(DefaultTableModel trailTableModel) {
        String query = "SELECT TrailID, Name, Difficulty, Length, Elevation FROM Trail";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            trailTableModel.setRowCount(0);

            while (rs.next()) {
                int trailID = rs.getInt("TrailID");
                String name = rs.getString("Name");
                String difficulty = rs.getString("Difficulty");
                float length = rs.getFloat("Length");
                int elevation = rs.getInt("Elevation");

                trailTableModel.addRow(new Object[]{trailID, name, difficulty, length, elevation});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadPhotographer(DefaultTableModel photographerTableModel) {
        String query = "SELECT PhotographerID, Name, Experience, TrailHiked, DistanceHiked, PhoneNumber FROM Photographer";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            photographerTableModel.setRowCount(0);

            while (rs.next()) {
                int photographerID = rs.getInt("PhotographerID");
                String name = rs.getString("Name");
                String experience = rs.getString("Experience");
                int trailHiked = rs.getInt("TrailHiked");
                float distanceHiked = rs.getFloat("DistanceHiked");
                String phoneNumber = rs.getString("PhoneNumber");

                photographerTableModel.addRow(new Object[]{photographerID, name, experience, trailHiked, distanceHiked, phoneNumber});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }

    }

    public void loadCamper(DefaultTableModel camperTableModel) {
        String query = "SELECT CamperID, Name, TentType, TrailHiked, DistanceHiked, PhoneNumber FROM Camper";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            camperTableModel.setRowCount(0);

            while (rs.next()) {
                int camperID = rs.getInt("CamperID");
                String name = rs.getString("Name");
                String tentType = rs.getString("TentType");
                int trailHiked = rs.getInt("TrailHiked");
                float distanceHiked = rs.getFloat("DistanceHiked");
                String phoneNumber = rs.getString("PhoneNumber");

                camperTableModel.addRow(new Object[]{camperID, name, tentType, trailHiked, distanceHiked, phoneNumber});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadReview(DefaultTableModel reviewTableModel) {
        String query = "SELECT ReviewID, Title, Body, CamperID, Timestamp, TrailID, Score FROM Review";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            reviewTableModel.setRowCount(0);

            while (rs.next()) {
                int reviewID = rs.getInt("ReviewID");
                String title = rs.getString("Title");
                String body = rs.getString("Body");
                int camperID = rs.getInt("CamperID");
                Timestamp timestamp = rs.getTimestamp("Timestamp");
                int trailID = rs.getInt("TrailID");
                int score = rs.getInt("Score");

                reviewTableModel.addRow(new Object[]{reviewID, title, body, camperID, timestamp, trailID, score});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadPhotoOf(DefaultTableModel photoTableModel) {
        String query = "SELECT PhotoID, Latitude, Longitude, ResX, ResY, ISO, F_Value, UploadDate FROM Photo_Of";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            photoTableModel.setRowCount(0);

            while (rs.next()) {
                int photoID = rs.getInt("PhotoID");
                float latitude = rs.getFloat("Latitude");
                float longitude = rs.getFloat("Longitude");
                int resX = rs.getInt("ResX");
                int resY = rs.getInt("ResY");
                int iso = rs.getInt("ISO");
                float fValue = rs.getFloat("F_Value");
                Date dateTaken = rs.getDate("UploadDate");


                photoTableModel.addRow(new Object[]{latitude, longitude, photoID, resX, resY, iso, fValue, dateTaken});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadWeatherInfo(DefaultTableModel weatherTableModel) {
        String query = "SELECT WeatherID, Longitude, Temp, Humidity, TimeAt FROM Weather_Info";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            weatherTableModel.setRowCount(0);

            while (rs.next()) {
                int weatherID = rs.getInt("WeatherID");
                float longitude = rs.getFloat("Longitude");
                float temp = rs.getFloat("Temp");
                int humidity = rs.getInt("Humidity");
                Date time = rs.getDate("TimeAt");

                weatherTableModel.addRow(new Object[]{weatherID, longitude, temp, humidity, time});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadLocation(DefaultTableModel locationTableModel) {
        String query = "SELECT Latitude, Longitude, Name FROM Location";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            locationTableModel.setRowCount(0);

            while (rs.next()) {
                float latitude = rs.getFloat("Latitude");
                float longitude = rs.getFloat("Longitude");
                String name = rs.getString("Name");

                locationTableModel.addRow(new Object[]{latitude, longitude, name});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadCamera(DefaultTableModel cameraTableModel) {
        String query = "SELECT CameraID, Brand, Model, Resolution FROM Camera";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            cameraTableModel.setRowCount(0);

            while (rs.next()) {
                int cameraID = rs.getInt("CameraID");
                String brand = rs.getString("Brand");
                String model = rs.getString("Model");
                String res = rs.getString("Resolution");

                cameraTableModel.addRow(new Object[]{cameraID, brand, model, res});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadHas(DefaultTableModel hasTableModel) {
        String query = "SELECT PhotographerID, CameraID, PurchaseDate FROM Has";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            hasTableModel.setRowCount(0);

            while (rs.next()) {
                int photographerID = rs.getInt("PhotographerID");
                int cameraID = rs.getInt("CameraID");
                Date purchaseDate = rs.getDate("PurchaseDate");

                hasTableModel.addRow(new Object[]{photographerID, cameraID, purchaseDate});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadHikedTrail(DefaultTableModel hikedTrailTableModel) {
        String query = "SELECT CamperID, TrailID, TimeTaken FROM Hiked_Trail";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            hikedTrailTableModel.setRowCount(0);

            while (rs.next()) {
                int camperID = rs.getInt("CamperID");
                int trailID = rs.getInt("TrailID");
                float timeTaken = rs.getFloat("TimeTaken");

                hikedTrailTableModel.addRow(new Object[]{trailID, camperID, timeTaken});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadIsAt(DefaultTableModel isAtTableModel) {
        String query = "SELECT TrailID, Latitude, Longitude FROM IsAt";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            isAtTableModel.setRowCount(0);

            while (rs.next()) {
                int trailID = rs.getInt("TrailID");
                float latitude = rs.getFloat("Latitude");
                float longitude = rs.getFloat("Longitude");

                isAtTableModel.addRow(new Object[]{trailID, latitude, longitude});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadLengthElevationTime(DefaultTableModel lengthElevationTimeTableModel) {
        String query = "SELECT * FROM LengthElevationTime";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            lengthElevationTimeTableModel.setRowCount(0);

            while (rs.next()) {
                int length = rs.getInt("Length");
                int elevation = rs.getInt("Elevation");
                int time = rs.getInt("EstimatedTime");

                lengthElevationTimeTableModel.addRow(new Object[]{length, elevation, time});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadSleepsAt(DefaultTableModel sleepsAtTableModel) {
        String query = "SELECT CamperID, Latitude, Longitude, CheckInDate, CheckOutDate FROM SleepsAt";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            sleepsAtTableModel.setRowCount(0);

            while (rs.next()) {
                int camperID = rs.getInt("CamperID");
                float latitude = rs.getFloat("Latitude");
                float longitude = rs.getFloat("Longitude");
                Date checkInDate = rs.getDate("CheckInDate");
                Date checkOutDate = rs.getDate("CheckOutDate");

                sleepsAtTableModel.addRow(new Object[]{camperID, latitude, longitude, checkInDate, checkOutDate});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadTakes(DefaultTableModel takesTableModel) {
        String query = "SELECT PhotographerID, PhotoID FROM Takes";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            takesTableModel.setRowCount(0);

            while (rs.next()) {
                int photographerID = rs.getInt("PhotographerID");
                int photoID = rs.getInt("PhotoID");

                takesTableModel.addRow(new Object[]{photographerID, photoID});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadTempHumidityLocation(DefaultTableModel tempHumidityLocationTableModel) {
        String query = "SELECT Temp, Humidity, Latitude FROM TempHumidity_Location";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            tempHumidityLocationTableModel.setRowCount(0);

            while (rs.next()) {
                float temp = rs.getFloat("Temp");
                int humidity = rs.getInt("Humidity");
                float latitude = rs.getFloat("Latitude");

                tempHumidityLocationTableModel.addRow(new Object[]{temp, humidity, latitude});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }

    public void loadTrailUSP(DefaultTableModel trailUSPTableModel) {
        String query = "SELECT TrailID, TagName, Description FROM Trail_USP";

        try (PreparedStatement ps = getConnection().prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            trailUSPTableModel.setRowCount(0);

            while (rs.next()) {
                int trailID = rs.getInt("TrailID");
                String tagName = rs.getString("TagName");
                String desc = rs.getString("Description");

                trailUSPTableModel.addRow(new Object[]{trailID, tagName, desc});
            }

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
    }
}
