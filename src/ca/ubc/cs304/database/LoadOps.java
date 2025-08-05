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
    
}
