package ca.ubc.cs304.database;

import ca.ubc.cs304.model.*;
import reference.util.PrintablePreparedStatement;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SelectionOps extends DatabaseConnectionHandler {
    private static final String EXCEPTION_TAG = "[EXCEPTION]";

    public SelectionOps(Connection connection) {
        super();
        this.connection = connection;
    }

    /**
     * Select trails based on user-specified filtering conditions.
     * useAndLogic If true uses AND, if false uses OR for combining conditions
     */
    public List<String[]> selectTrailsWithConditions(Integer difficulty, Integer minLength, 
            Integer maxLength, Integer minElevation, Integer maxElevation, boolean useAndLogic) {
        List<String[]> results = new ArrayList<>();
        
        StringBuilder queryBuilder = new StringBuilder("SELECT TrailID, Name, Length, Elevation, Difficulty FROM Trail");
        List<Object> parameters = new ArrayList<>();
        List<String> conditions = new ArrayList<>();
        
        if (difficulty != null) {
            conditions.add("Difficulty = ?");
            parameters.add(difficulty);
        }
        
        if (minLength != null) {
            conditions.add("Length >= ?");
            parameters.add(minLength);
        }
        
        if (maxLength != null) {
            conditions.add("Length <= ?");
            parameters.add(maxLength);
        }
        
        if (minElevation != null) {
            conditions.add("Elevation >= ?");
            parameters.add(minElevation);
        }
        
        if (maxElevation != null) {
            conditions.add("Elevation <= ?");
            parameters.add(maxElevation);
        }
        
        if (!conditions.isEmpty()) {
            queryBuilder.append(" WHERE ");
            String connector = useAndLogic ? " AND " : " OR ";
            for (int i = 0; i < conditions.size(); i++) {
                queryBuilder.append(conditions.get(i));
                if (i < conditions.size() - 1) {
                    queryBuilder.append(connector);
                }
            }
        }
        
        queryBuilder.append(" ORDER BY Name");
        String query = queryBuilder.toString();
        
        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                getConnection().prepareStatement(query), query, false)) {
            
            for (int i = 0; i < parameters.size(); i++) {
                ps.setObject(i + 1, parameters.get(i));
            }
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String[] row = {
                    String.valueOf(rs.getInt("TrailID")),
                    rs.getString("Name"),
                    String.valueOf(rs.getInt("Length")),
                    String.valueOf(rs.getInt("Elevation")),
                    String.valueOf(rs.getInt("Difficulty"))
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
     * Select campers based on user-specified filtering conditions.
     * useAndLogic If true uses AND, if false uses OR for combining conditions
     */
    public List<String[]> selectCampersWithConditions(String tentType, Float minDistance, 
            Float maxDistance, Integer minTrailsHiked, boolean useAndLogic) {
        List<String[]> results = new ArrayList<>();
        
        StringBuilder queryBuilder = new StringBuilder("SELECT CamperID, Name, TentType, TrailHiked, DistanceHiked, PhoneNumber FROM Camper");
        List<Object> parameters = new ArrayList<>();
        List<String> conditions = new ArrayList<>();
        
        if (tentType != null && !tentType.trim().isEmpty()) {
            conditions.add("TentType = ?");
            parameters.add(tentType);
        }
        
        if (minDistance != null) {
            conditions.add("DistanceHiked >= ?");
            parameters.add(minDistance);
        }
        
        if (maxDistance != null) {
            conditions.add("DistanceHiked <= ?");
            parameters.add(maxDistance);
        }
        
        if (minTrailsHiked != null) {
            conditions.add("TrailHiked >= ?");
            parameters.add(minTrailsHiked);
        }
        
        if (!conditions.isEmpty()) {
            queryBuilder.append(" WHERE ");
            String connector = useAndLogic ? " AND " : " OR ";
            for (int i = 0; i < conditions.size(); i++) {
                queryBuilder.append(conditions.get(i));
                if (i < conditions.size() - 1) {
                    queryBuilder.append(connector);
                }
            }
        }
        
        queryBuilder.append(" ORDER BY Name");
        String query = queryBuilder.toString();
        
        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                getConnection().prepareStatement(query), query, false)) {
            
            for (int i = 0; i < parameters.size(); i++) {
                ps.setObject(i + 1, parameters.get(i));
            }
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String[] row = {
                    String.valueOf(rs.getInt("CamperID")),
                    rs.getString("Name"),
                    rs.getString("TentType"),
                    String.valueOf(rs.getInt("TrailHiked")),
                    String.valueOf(rs.getFloat("DistanceHiked")),
                    rs.getString("PhoneNumber")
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
     * Select photos based on user-specified filtering conditions.
     * useAndLogic If true uses AND, if false uses OR for combining conditions
     */
    public List<String[]> selectPhotosWithConditions(Integer minIso, Integer maxIso,
            Integer minResX, Integer maxResX, Float minFValue, Float maxFValue, boolean useAndLogic) {
        List<String[]> results = new ArrayList<>();
        
        StringBuilder queryBuilder = new StringBuilder("SELECT PhotoID, Latitude, Longitude, ResX, ResY, Iso, F_Value, UploadDate FROM Photo_Of");
        List<Object> parameters = new ArrayList<>();
        List<String> conditions = new ArrayList<>();
        
        if (minIso != null) {
            conditions.add("Iso >= ?");
            parameters.add(minIso);
        }
        
        if (maxIso != null) {
            conditions.add("Iso <= ?");
            parameters.add(maxIso);
        }
        
        if (minResX != null) {
            conditions.add("ResX >= ?");
            parameters.add(minResX);
        }
        
        if (maxResX != null) {
            conditions.add("ResX <= ?");
            parameters.add(maxResX);
        }
        
        if (minFValue != null) {
            conditions.add("F_Value >= ?");
            parameters.add(minFValue);
        }
        
        if (maxFValue != null) {
            conditions.add("F_Value <= ?");
            parameters.add(maxFValue);
        }
        
        if (!conditions.isEmpty()) {
            queryBuilder.append(" WHERE ");
            String connector = useAndLogic ? " AND " : " OR ";
            for (int i = 0; i < conditions.size(); i++) {
                queryBuilder.append(conditions.get(i));
                if (i < conditions.size() - 1) {
                    queryBuilder.append(connector);
                }
            }
        }
        
        queryBuilder.append(" ORDER BY PhotoID");
        String query = queryBuilder.toString();
        
        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                getConnection().prepareStatement(query), query, false)) {
          
            for (int i = 0; i < parameters.size(); i++) {
                ps.setObject(i + 1, parameters.get(i));
            }
            
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                String[] row = {
                    String.valueOf(rs.getInt("PhotoID")),
                    String.valueOf(rs.getFloat("Latitude")),
                    String.valueOf(rs.getFloat("Longitude")),
                    String.valueOf(rs.getInt("ResX")),
                    String.valueOf(rs.getInt("ResY")),
                    String.valueOf(rs.getInt("Iso")),
                    String.valueOf(rs.getFloat("F_Value")),
                    rs.getDate("UploadDate").toString()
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