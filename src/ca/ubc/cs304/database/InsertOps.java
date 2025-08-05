
package ca.ubc.cs304.database;

import ca.ubc.cs304.model.*;
import reference.util.PrintablePreparedStatement;

import java.sql.*;

public class InsertOps extends DatabaseConnectionHandler {
    private static final String EXCEPTION_TAG = "[EXCEPTION]";
	// private static final String WARNING_TAG = "[WARNING]";
    private static final int UNKNOWN = -1;


    public InsertOps(Connection connection) {
        super();
        this.connection = connection;
    }

    // Camera
    public boolean insertCamera(Camera camera) {
        try {
            String query = "INSERT INTO Camera (cameraID, brand, model, resolution) VALUES (?, ?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            ps.setInt(1, camera.getCameraID());
            ps.setString(2, camera.getBrand());
            ps.setString(3, camera.getModel());

            if (camera.getResolution() == null || camera.getResolution().trim().isEmpty()) {
                ps.setNull(4, java.sql.Types.VARCHAR);
            } else {
                ps.setString(4, camera.getResolution());
            }

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }

    // Camper
    public boolean insertCamper(Camper camper) {
        try {
            String query = "INSERT INTO Camper (camperID, name, tentType, trailHiked, distanceHiked, phoneNumber) VALUES (?, ?, ?, ?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            ps.setInt(1, camper.getCamperID());
            ps.setString(2, camper.getName());

            if (camper.getTentType() == null || camper.getTentType().trim().isEmpty()) {
                ps.setNull(3, java.sql.Types.VARCHAR);
            } else {
                ps.setString(3, camper.getTentType());
            }

            ps.setInt(4, camper.getTrailHiked());
            ps.setFloat(5, camper.getDistanceHiked());
            ps.setString(6, camper.getPhoneNumber());

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }

    // Has
    public boolean insertHas(Has has) {
        try {
            String query = "INSERT INTO Has (photographerID, cameraID, purchaseDate) VALUES (?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            ps.setInt(1, has.getPhotographerID());
            ps.setInt(2, has.getCameraID());
            ps.setDate(3, has.getPurchaseDate());

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }



    // HikedTrail
    public boolean insertHikedTrail(HikedTrail hikedTrail) {
        try {
            String query = "INSERT INTO Hiked_Trail (camperID, trailID, timeTaken) VALUES (?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            ps.setInt(1, hikedTrail.getCamperID());
            ps.setInt(2, hikedTrail.getTrailID());
            ps.setFloat(3, hikedTrail.getTimeTaken());

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }

    // IsAt
    public boolean insertIsAt(IsAt isAt) {
        try {
            String query = "INSERT INTO IsAt (trailID, latitude, longitude) VALUES (?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            ps.setInt(1, isAt.getTrailID());
            ps.setFloat(2, isAt.getLatitude());
            ps.setFloat(3, isAt.getLongitude());

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }


    // LengthElevationTime
    public boolean insertLengthElevationTime(LengthElevationTime let) {
        try {
            String query = "INSERT INTO LengthElevationTime (length, elevation, estimatedTime) VALUES (?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            ps.setInt(1, let.getLength());
            ps.setInt(2, let.getElevation());
            ps.setInt(3, let.getEstimatedTime());

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }

    // Location
    public boolean insertLocation(Location location) {
        try {
            String query = "INSERT INTO Location (latitude, longitude, name) VALUES (?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            ps.setFloat(1, location.getLatitude());
            ps.setFloat(2, location.getLongitude());

            if (location.getName() == null || location.getName().trim().isEmpty()) {
                ps.setNull(3, java.sql.Types.VARCHAR);
            } else {
                ps.setString(3, location.getName());
            }

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }

    // Photographer
    public boolean insertPhotographer(Photographer photographer) {
        try {
            String query = "INSERT INTO Photographer (photographerID, name, experience, trailHiked, distanceHiked, phoneNumber) VALUES (?, ?, ?, ?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            ps.setInt(1, photographer.getPhotographerID());
            ps.setString(2, photographer.getName());

            if (photographer.getExperience() == null || photographer.getExperience().trim().isEmpty()) {
                ps.setNull(3, java.sql.Types.VARCHAR);
            } else {
                ps.setString(3, photographer.getExperience());
            }

            ps.setInt(4, photographer.getTrailHiked());
            ps.setFloat(5, photographer.getDistanceHiked());
            ps.setString(6, photographer.getPhoneNumber());

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }

    // PhotoOf
    public boolean insertPhotoOf(PhotoOf photo) {
        try {
            String query = "INSERT INTO Photo_Of (photoID, latitude, longitude, resX, resY, iso, f_value, uploadDate) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            ps.setInt(1, photo.getPhotoID());
            ps.setFloat(2, photo.getLatitude());
            ps.setFloat(3, photo.getLongitude());
            ps.setInt(4, photo.getResX());
            ps.setInt(5, photo.getResY());
            ps.setInt(6, photo.getIso());
            ps.setFloat(7, photo.getFValue());
            ps.setDate(8, photo.getUploadDate());

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }

    // Review
    public boolean insertReview(Review review) {
        try {
            String query = "INSERT INTO Review (reviewID, title, body, camperID, timestamp, trailID, score) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            ps.setInt(1, review.getReviewID());
            ps.setString(2, review.getTitle());

            if (review.getBody() == null || review.getBody().trim().isEmpty()) {
                ps.setNull(3, java.sql.Types.VARCHAR);
            } else {
                ps.setString(3, review.getBody());
            }

            ps.setInt(4, review.getCamperID());
            ps.setTimestamp(5, review.getTimestamp());
            ps.setInt(6, review.getTrailID());

            if (review.getScore() == UNKNOWN) {
                ps.setNull(7, java.sql.Types.INTEGER);
            } else {
                ps.setInt(7, review.getScore());
            }

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }

    // SleepsAt
    public boolean insertSleepsAt(SleepsAt sleepsAt) {
        try {
            String query = "INSERT INTO SleepsAt (camperID, latitude, longitude, checkInDate, checkOutDate) VALUES (?, ?, ?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            ps.setInt(1, sleepsAt.getCamperID());
            ps.setFloat(2, sleepsAt.getLatitude());
            ps.setFloat(3, sleepsAt.getLongitude());
            ps.setDate(4, sleepsAt.getCheckInDate());

            if (sleepsAt.getCheckOutDate() == null) {
                ps.setNull(5, java.sql.Types.DATE);
            } else {
                ps.setDate(5, sleepsAt.getCheckOutDate());
            }

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }

    // Takes
    public boolean insertTakes(Takes takes) {
        try {
            String query = "INSERT INTO Takes (photographerID, photoID) VALUES (?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            if (takes.getPhotographerID() == UNKNOWN) {
                ps.setNull(1, java.sql.Types.INTEGER);
            } else {
                ps.setInt(1, takes.getPhotographerID());
            }

            ps.setInt(2, takes.getPhotoID());

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }


    
    // TempHumidityLocation
    public boolean insertTempHumidityLocation(TempHumidityLocation thl) {
        try {
            String query = "INSERT INTO TempHumidity_Location (temp, humidity, latitude) VALUES (?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            ps.setFloat(1, thl.getTemp());
            ps.setInt(2, thl.getHumidity());

            if (thl.getLatitude() == UNKNOWN) {
                ps.setNull(3, java.sql.Types.FLOAT);
            } else {
                ps.setFloat(3, thl.getLatitude());
            }

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }

    // Trail
    public boolean insertTrail(Trail trail) {
        try {
            String query = "INSERT INTO Trail (trailID, name, length, elevation, difficulty) VALUES (?, ?, ?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);
            ps.setInt(1, trail.getTrailID());
            ps.setString(2, trail.getName());
 

            if (trail.getLength() == UNKNOWN) {
                ps.setNull(3, java.sql.Types.INTEGER);
            } else {
                ps.setInt(3, trail.getLength());
            }

            if (trail.getElevation() == UNKNOWN) {
                ps.setNull(4, java.sql.Types.INTEGER);
            } else {
                ps.setInt(4, trail.getElevation());
            }

            if (trail.getDifficulty() == UNKNOWN) {
                ps.setNull(5, java.sql.Types.INTEGER);
            } else {
                ps.setInt(5, trail.getDifficulty());
            }

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;

        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }

    // TrailUSP
    public boolean insertTrailUSP(TrailUSP trailUSP) {
        try {
            String query = "INSERT INTO Trail_USP (trailID, tagName, description) VALUES (?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            if (trailUSP.getTrailID() == UNKNOWN) {
                ps.setNull(1, java.sql.Types.INTEGER);
            } else {
                ps.setInt(1, trailUSP.getTrailID());
            }

            ps.setString(2, trailUSP.getTagName());
            ps.setString(3, trailUSP.getDescription());

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }


    // WeatherInfo
    public boolean insertWeatherInfo(WeatherInfo weatherInfo) {
        try {
            String query = "INSERT INTO Weather_Info (weatherID, longitude, temp, humidity, timeAt) VALUES (?, ?, ?, ?, ?)";
            PrintablePreparedStatement ps = new PrintablePreparedStatement(getConnection().prepareStatement(query), query, false);

            ps.setInt(1, weatherInfo.getWeatherID());
            ps.setFloat(2, weatherInfo.getLongitude());
            ps.setFloat(3, weatherInfo.getTemp());
            ps.setInt(4, weatherInfo.getHumidity());
            ps.setDate(5, weatherInfo.getTime());

            ps.executeUpdate();
            getConnection().commit();
            ps.close();
            return true;
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
            rollbackConnection();
            return false;
        }
    }


    private void rollbackConnection() {
		try  {
			getConnection().rollback();
		} catch (SQLException e) {
			System.out.println(EXCEPTION_TAG + " " + e.getMessage());
		}
	}
}