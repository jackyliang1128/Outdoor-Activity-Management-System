package ca.ubc.cs304.database;

import reference.util.PrintablePreparedStatement;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JoinOps extends DatabaseConnectionHandler {
    private static final String EXCEPTION_TAG = "[EXCEPTION]";

    public JoinOps(Connection connection) {
        super();
        this.connection = connection;
    }

    /**
     * Find campers who have reviewed trails at specific locations
     * User provides location name to filter results
     */
    public List<String[]> getCampersWhoReviewedTrailsAtLocation(String locationName) {
        List<String[]> results = new ArrayList<>();
        
        String query = "SELECT DISTINCT c.Name AS CamperName, c.PhoneNumber, " +
                      "t.Name AS TrailName, l.Name AS LocationName, " +
                      "r.Title AS ReviewTitle, r.Score " +
                      "FROM Camper c " +
                      "INNER JOIN Review r ON c.CamperID = r.CamperID " +
                      "INNER JOIN Trail t ON r.TrailID = t.TrailID " +
                      "INNER JOIN IsAt ia ON t.TrailID = ia.TrailID " +
                      "INNER JOIN Location l ON ia.Latitude = l.Latitude AND ia.Longitude = l.Longitude " +
                      "WHERE l.Name = ? " +
                      "ORDER BY r.Score DESC";
        
        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                getConnection().prepareStatement(query), query, false)) {
            
            ps.setString(1, locationName);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String[] row = {
                    rs.getString("CamperName"),
                    rs.getString("PhoneNumber"),
                    rs.getString("TrailName"),
                    rs.getString("LocationName"),
                    rs.getString("ReviewTitle"),
                    String.valueOf(rs.getInt("Score"))
                };
                results.add(row);
            }
            
            rs.close();
            
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
        
        return results;
    }
    
    /**
     * Find photographers and their camera details who have taken photos at a specific difficulty level trail
     * User provides difficulty level to filter results
     */
    public List<String[]> getPhotographersWithCamerasAtDifficultyLevel(int difficultyLevel) {
        List<String[]> results = new ArrayList<>();
        
        String query = "SELECT DISTINCT p.Name AS PhotographerName, p.Experience, p.PhoneNumber, " +
                      "c.Brand, c.Model, c.Resolution, t.Name AS TrailName " +
                      "FROM Photographer p " +
                      "INNER JOIN Takes tk ON p.PhotographerID = tk.PhotographerID " +
                      "INNER JOIN Photo_Of po ON tk.PhotoID = po.PhotoID " +
                      "INNER JOIN IsAt ia ON po.Latitude = ia.Latitude AND po.Longitude = ia.Longitude " +
                      "INNER JOIN Trail t ON ia.TrailID = t.TrailID " +
                      "LEFT JOIN Has h ON p.PhotographerID = h.PhotographerID " +
                      "LEFT JOIN Camera c ON h.CameraID = c.CameraID " +
                      "WHERE t.Difficulty = ? " +
                      "ORDER BY p.Name";
        
        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                getConnection().prepareStatement(query), query, false)) {
            
            ps.setInt(1, difficultyLevel);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String[] row = {
                    rs.getString("PhotographerName"),
                    rs.getString("Experience"),
                    rs.getString("PhoneNumber"),
                    rs.getString("Brand") != null ? rs.getString("Brand") : "No Camera",
                    rs.getString("Model") != null ? rs.getString("Model") : "No Camera",
                    rs.getString("Resolution") != null ? rs.getString("Resolution") : "N/A",
                    rs.getString("TrailName")
                };
                results.add(row);
            }
            
            rs.close();
            
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
        
        return results;
    }
}