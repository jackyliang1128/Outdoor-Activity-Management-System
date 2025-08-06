package ca.ubc.cs304.database;

import ca.ubc.cs304.model.*;
import reference.util.PrintablePreparedStatement;

import java.sql.*;

public class DeleteOps extends DatabaseConnectionHandler {
    public DeleteOps(Connection connection) {
        super();
        this.connection = connection;
    }

    public boolean deleteLocation(float latitude, float longitude) {
        String sql = "DELETE FROM Location WHERE Latitude = ? AND Longitude = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setFloat(1, latitude);
            stmt.setFloat(2, longitude);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deleteIsAt(int trailID) {
        String sql = "DELETE FROM IsAt WHERE TrailID = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, trailID);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deleteTempHumidityLocation(float temp, int humidity) {
        String sql = "DELETE FROM TempHumidity_Location WHERE Temp = ? AND Humidity = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setFloat(1, temp);
            stmt.setInt(2, humidity);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deleteWeatherInfo(int weatherID) {
        String sql = "DELETE FROM Weather_Info WHERE WeatherID = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, weatherID);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deletePhotoOf(int photoID) {
        String sql = "DELETE FROM Photo_Of WHERE PhotoID = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, photoID);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deleteTakes(int photoID) {
        String sql = "DELETE FROM Takes WHERE PhotoID = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, photoID);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deleteTrailUSP(int trailID, String tagName) {
        String sql = "DELETE FROM Trail_USP WHERE TrailID = ? AND TagName = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, trailID);
            stmt.setString(2, tagName);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deleteLengthElevationTime(int length, int elevation) {
        String sql = "DELETE FROM LengthElevationTime WHERE Length = ? AND Elevation = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, length);
            stmt.setInt(2, elevation);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deleteTrail(int trailID) {
        String sql = "DELETE FROM Trail WHERE TrailID = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, trailID);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deleteReview(int reviewID) {
        String sql = "DELETE FROM Review WHERE ReviewID = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, reviewID);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deleteHikedTrail(int camperID, int trailID, Time timeTaken) {
        String sql = "DELETE FROM Hiked_Trail WHERE CamperID = ? AND TrailID = ? AND TimeTaken = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, camperID);
            stmt.setInt(2, trailID);
            stmt.setTime(3, timeTaken);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deleteCamera(int cameraID) {
        String sql = "DELETE FROM Camera WHERE CameraID = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, cameraID);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deletePhotographer(int photographerID) {
        String sql = "DELETE FROM Photographer WHERE PhotographerID = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, photographerID);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deleteCamper(int camperID) {
        String sql = "DELETE FROM Camper WHERE CamperID = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, camperID);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deleteHas(int photographerID, int cameraID) {
        String sql = "DELETE FROM Has WHERE PhotographerID = ? AND CameraID = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, photographerID);
            stmt.setInt(2, cameraID);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean deleteSleepsAt(int camperID, float latitude, float longitude, Date checkInDate) {
        String sql = "DELETE FROM SleepsAt WHERE CamperID = ? AND Latitude = ? AND Longitude = ? AND CheckInDate = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, camperID);
            stmt.setFloat(2, latitude);
            stmt.setFloat(3, longitude);
            stmt.setDate(4, checkInDate);
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }
}
