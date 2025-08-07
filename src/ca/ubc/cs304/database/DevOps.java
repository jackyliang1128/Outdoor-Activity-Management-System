package ca.ubc.cs304.database;

import java.sql.*;


public class DevOps extends DatabaseConnectionHandler {

    public DevOps(Connection connection) {
        super();
        this.connection = connection;
    }

    public String sqlQuery(String sql) {
        StringBuilder output = new StringBuilder();
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            boolean hasResultSet = stmt.execute();
            if (hasResultSet) {
                try (ResultSet rs = stmt.getResultSet()) {
                    ResultSetMetaData meta = rs.getMetaData();
                    int columnCount = meta.getColumnCount();
                    // Print column names
                    for (int i = 1; i <= columnCount; i++) {
                        output.append(meta.getColumnName(i));
                        if (i < columnCount) output.append(" | ");
                    }
                    output.append("\n");
                    // Print rows
                    while (rs.next()) {
                        for (int i = 1; i <= columnCount; i++) {
                            output.append(rs.getString(i));
                            if (i < columnCount) output.append(" | ");
                        }
                        output.append("\n");
                    }
                }
            } else {
                int updateCount = stmt.getUpdateCount();
                output.append("Update count: ").append(updateCount).append("\n");
            }
        } catch (SQLException e) {
            output.append("[EXCEPTION] ").append(e.getMessage()).append("\n");
        }
        return output.toString();
    }
}
