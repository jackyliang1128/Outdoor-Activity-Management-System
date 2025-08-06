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
    }

    public void loadCamper(DefaultTableModel camperTableModel) {
    }

    public void loadReview(DefaultTableModel reviewTableModel) {
    }

    public void loadPhotoOf(DefaultTableModel photoTableModel) {
    }

    public void loadWeatherInfo(DefaultTableModel weatherTableModel) {
    }

    public void loadLocation(DefaultTableModel locationTableModel) {
    }

    public void loadCamera(DefaultTableModel cameraTableModel) {
    }

    public void loadHas(DefaultTableModel hasTableModel) {
    }

    public void loadHikedTrail(DefaultTableModel hikedTrailTableModel) {
        
    }

    public void loadIsAt(DefaultTableModel isAtTableModel) {
    }

    public void loadLengthElevationTime(DefaultTableModel lengthElevationTimeTableModel) {
    }

    public void loadSleepsAt(DefaultTableModel sleepsAtTableModel) {
    }

    public void loadTakes(DefaultTableModel takesTableModel) {
    }

    public void loadTempHumidityLocation(DefaultTableModel tempHumidityLocationTableModel) {
    }

    public void loadTrailUSP(DefaultTableModel trailUSPTableModel) {

    }
}
