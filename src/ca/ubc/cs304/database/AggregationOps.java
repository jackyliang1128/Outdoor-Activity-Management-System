package ca.ubc.cs304.database;

import ca.ubc.cs304.model.*;
import reference.util.PrintablePreparedStatement;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AggregationOps extends DatabaseConnectionHandler {
    private static final String EXCEPTION_TAG = "[EXCEPTION]";

    public AggregationOps(Connection connection) {
        super();
        this.connection = connection;
    }

    /**
     * Aggregation with GROUP BY: Count number of trails by difficulty level
     * Dynamic query - results change based on current data in database
     */
    public List<String[]> countTrailsByDifficulty() {
        List<String[]> results = new ArrayList<>();
        
        String query = "SELECT Difficulty, COUNT(*) AS TrailCount " +
                      "FROM Trail " +
                      "GROUP BY Difficulty " +
                      "ORDER BY Difficulty";
        
        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                getConnection().prepareStatement(query), query, false)) {
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String[] row = {
                    String.valueOf(rs.getInt("Difficulty")),
                    String.valueOf(rs.getInt("TrailCount"))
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
     * Aggregation with HAVING: Get trails with average review score above a certain threshold
     * Only shows trails that have more than 1 review and average score >= threshold
     * @param minAverageScore Minimum average score threshold
     */
    public List<String[]> getTrailsWithHighAverageScore(double minAverageScore) {
        List<String[]> results = new ArrayList<>();
        
        String query = "SELECT t.Name, AVG(r.Score) AS AvgScore, COUNT(r.ReviewID) AS ReviewCount, " +
                      "MIN(r.Score) AS MinScore, MAX(r.Score) AS MaxScore " +
                      "FROM Trail t " +
                      "INNER JOIN Review r ON t.TrailID = r.TrailID " +
                      "GROUP BY t.TrailID, t.Name " +
                      "HAVING COUNT(r.ReviewID) > 1 AND AVG(r.Score) >= ? " +
                      "ORDER BY AVG(r.Score) DESC";
        
        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                getConnection().prepareStatement(query), query, false)) {
            
            ps.setDouble(1, minAverageScore);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String[] row = {
                    rs.getString("Name"),
                    String.format("%.2f", rs.getDouble("AvgScore")),
                    String.valueOf(rs.getInt("ReviewCount")),
                    String.valueOf(rs.getInt("MinScore")),
                    String.valueOf(rs.getInt("MaxScore"))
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
     * Nested Aggregation with GROUP BY: Average number of photos taken per location by photographers
     * Uses nested subquery to find average photos per location for each photographer
     */
    public List<String[]> getAveragePhotosPerLocationByPhotographer() {
        List<String[]> results = new ArrayList<>();
        
        String query = "SELECT p.Name AS PhotographerName, " +
                      "AVG(PhotosPerLocation.PhotoCount) AS AvgPhotosPerLocation, " +
                      "COUNT(PhotosPerLocation.LocationCount) AS LocationsVisited " +
                      "FROM Photographer p " +
                      "INNER JOIN (" +
                      "    SELECT t.PhotographerID, " +
                      "           po.Latitude, po.Longitude, " +
                      "           COUNT(po.PhotoID) AS PhotoCount, " +
                      "           1 AS LocationCount " +
                      "    FROM Takes t " +
                      "    INNER JOIN Photo_Of po ON t.PhotoID = po.PhotoID " +
                      "    GROUP BY t.PhotographerID, po.Latitude, po.Longitude" +
                      ") PhotosPerLocation ON p.PhotographerID = PhotosPerLocation.PhotographerID " +
                      "GROUP BY p.PhotographerID, p.Name " +
                      "HAVING COUNT(PhotosPerLocation.LocationCount) >= 2 " +
                      "ORDER BY AVG(PhotosPerLocation.PhotoCount) DESC";
        
        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                getConnection().prepareStatement(query), query, false)) {
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String[] row = {
                    rs.getString("PhotographerName"),
                    String.format("%.2f", rs.getDouble("AvgPhotosPerLocation")),
                    String.valueOf(rs.getInt("LocationsVisited"))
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