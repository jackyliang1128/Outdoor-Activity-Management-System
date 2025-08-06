package ca.ubc.cs304.database;

import java.sql.Timestamp;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UpdateOps extends DatabaseConnectionHandler {

    public UpdateOps(Connection connection) {
        super();
        this.connection = connection;
    }

    public boolean updateTrail (int trailID,
                                String name, Integer length, Integer elevation, Integer difficulty) throws SQLException {
        try {

            List<String> fields = new ArrayList<>();
            List<Object> values = new ArrayList<>();

            if (name != null && !name.trim().isEmpty()) {
            fields.add("Name = ?");
            values.add(name);
            }
            
            if (length != null) {
                fields.add("Length = ?");
                values.add(length);
            }
            if (elevation != null) {
                fields.add("Elevation = ?");
                values.add(elevation);
            }
            if (difficulty != null) {
                fields.add("Difficulty = ?");
                values.add(difficulty);
            }

            if (fields.isEmpty()) {
                System.out.println("No fields to update.");
            }

            String sql = "UPDATE Trail SET " + String.join(", ", fields) + " WHERE TrailID = ?";
            values.add(trailID);

            PreparedStatement stmt = getConnection().prepareStatement(sql);
            for (int i = 0; i < values.size(); i++) {
                stmt.setObject(i + 1, values.get(i));
            }
            stmt.executeUpdate();
            return true;
    } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }

    public boolean updateReview(int reviewID, String title, String body, Integer camperID, Timestamp timestamp, Integer trailID, Integer score) throws SQLException {
        try {
            List<String> fields = new ArrayList<>();
            List<Object> values = new ArrayList<>();

            if (title != null && !title.trim().isEmpty()) {
                fields.add("Title = ?");
                values.add(title);
            }
            if (body != null && !body.trim().isEmpty()) {
                fields.add("Body = ?");
                values.add(body);
            }
            if (camperID != null) {
                fields.add("CamperID = ?");
                values.add(camperID);
            }
            if (timestamp != null) {
                fields.add("Timestamp = ?");
                values.add(timestamp);
            }
            if (trailID != null) {
                fields.add("TrailID = ?");
                values.add(trailID);
            }
            if (score != null) {
                fields.add("Score = ?");
                values.add(score);
            }

            String sql = "UPDATE Review SET " + String.join(", ", fields) + " WHERE ReviewID = ?";
            values.add(reviewID);

            PreparedStatement stmt = getConnection().prepareStatement(sql);
            for (int i = 0; i < values.size(); i++) {
                stmt.setObject(i + 1, values.get(i));
            }
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("[EXCEPTION] " + e.getMessage());
            return false;
        }
    }
}
