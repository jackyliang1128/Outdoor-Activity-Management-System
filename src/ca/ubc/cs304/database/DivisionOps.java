package ca.ubc.cs304.database;

import reference.util.PrintablePreparedStatement;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DivisionOps extends DatabaseConnectionHandler {
    private static final String EXCEPTION_TAG = "[EXCEPTION]";

    public DivisionOps(Connection connection) {
        super();
        this.connection = connection;
    }

    /**
     * Find campers who have hiked ALL trails
     */
    public List<String[]> getCampersWhoHikedAllTrails() {
        List<String[]> results = new ArrayList<>();
        
        String query = "SELECT c.Name, c.CamperID " +
                      "FROM Camper c " +
                      "WHERE NOT EXISTS (" +
                      "    SELECT t.TrailID " +
                      "    FROM Trail t " +
                      "    WHERE NOT EXISTS (" +
                      "        SELECT 1 " +
                      "        FROM Hiked_Trail ht " +
                      "        WHERE ht.CamperID = c.CamperID " +
                      "        AND ht.TrailID = t.TrailID" +
                      "    )" +
                      ")";
        
        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                getConnection().prepareStatement(query), query, false)) {
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String[] row = {
                    rs.getString("Name"),
                    String.valueOf(rs.getInt("CamperID"))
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
     * Find photographers who have taken photos at ALL locations
     */
    public List<String[]> getPhotographersWhoShotAllLocations() {
        List<String[]> results = new ArrayList<>();
        
        String query = "SELECT p.Name, p.PhotographerID " +
                      "FROM Photographer p " +
                      "WHERE NOT EXISTS (" +
                      "    SELECT l.Latitude, l.Longitude " +
                      "    FROM Location l " +
                      "    WHERE NOT EXISTS (" +
                      "        SELECT 1 " +
                      "        FROM Takes t " +
                      "        INNER JOIN Photo_Of po ON t.PhotoID = po.PhotoID " +
                      "        WHERE t.PhotographerID = p.PhotographerID " +
                      "        AND po.Latitude = l.Latitude " +
                      "        AND po.Longitude = l.Longitude" +
                      "    )" +
                      ")";
        
        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                getConnection().prepareStatement(query), query, false)) {
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String[] row = {
                    rs.getString("Name"),
                    String.valueOf(rs.getInt("PhotographerID"))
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
     * Find campers who have slept at ALL available locations
     */
    public List<String[]> getCampersWhoSleptAtAllLocations() {
        List<String[]> results = new ArrayList<>();
        
        String query = "SELECT c.Name, c.CamperID " +
                      "FROM Camper c " +
                      "WHERE NOT EXISTS (" +
                      "    SELECT l.Latitude, l.Longitude " +
                      "    FROM Location l " +
                      "    WHERE NOT EXISTS (" +
                      "        SELECT 1 " +
                      "        FROM SleepsAt sa " +
                      "        WHERE sa.CamperID = c.CamperID " +
                      "        AND sa.Latitude = l.Latitude " +
                      "        AND sa.Longitude = l.Longitude" +
                      "    )" +
                      ")";
        
        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                getConnection().prepareStatement(query), query, false)) {
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String[] row = {
                    rs.getString("Name"),
                    String.valueOf(rs.getInt("CamperID"))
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
     * Find trails that have been hiked by ALL campers
     */
    public List<String[]> getTrailsHikedByAllCampers() {
        List<String[]> results = new ArrayList<>();
        
        String query = "SELECT t.Name, t.TrailID " +
                      "FROM Trail t " +
                      "WHERE (" +
                      "    SELECT COUNT(DISTINCT ht.CamperID) " +
                      "    FROM Hiked_Trail ht " +
                      "    WHERE ht.TrailID = t.TrailID" +
                      ") = (" +
                      "    SELECT COUNT(*) " +
                      "    FROM Camper" +
                      ")";
        
        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                getConnection().prepareStatement(query), query, false)) {
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String[] row = {
                    rs.getString("Name"),
                    String.valueOf(rs.getInt("TrailID"))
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