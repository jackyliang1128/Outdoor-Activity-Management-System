package ca.ubc.cs304.database;

import ca.ubc.cs304.model.*;
import reference.util.PrintablePreparedStatement;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ProjectionOps extends DatabaseConnectionHandler {
    private static final String EXCEPTION_TAG = "[EXCEPTION]";
    private String schema;

    public ProjectionOps(Connection connection) {
        super();
        this.connection = connection;
        try {
            this.schema = connection.getSchema(); // OR use connection.getMetaData().getUserName()
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " Failed to get schema: " + e.getMessage());
            this.schema = null;
        }
    }

    public List<String> getAllTableNames() {
        List<String> tableNames = new ArrayList<>();
        try {
            DatabaseMetaData metaData = getConnection().getMetaData();
            ResultSet tables = metaData.getTables(null, schema, "%", new String[]{"TABLE"});

            while (tables.next()) {
                String tableName = tables.getString("TABLE_NAME");
                tableNames.add(tableName);
            }
            tables.close();
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
        return tableNames;
    }

    public List<String> getColumnNames(String tableName) {
        List<String> columnNames = new ArrayList<>();
        try {
            DatabaseMetaData metaData = getConnection().getMetaData();
            ResultSet columns = metaData.getColumns(null, schema, tableName, "%");

            while (columns.next()) {
                String columnName = columns.getString("COLUMN_NAME");
                columnNames.add(columnName);
            }
            columns.close();
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }
        return columnNames;
    }

    public List<String[]> projectAttributes(String tableName, List<String> selectedAttributes) {
        List<String[]> results = new ArrayList<>();
        if (selectedAttributes == null || selectedAttributes.isEmpty()) return results;

        StringBuilder queryBuilder = new StringBuilder("SELECT ");
        for (int i = 0; i < selectedAttributes.size(); i++) {
            queryBuilder.append("\"").append(selectedAttributes.get(i)).append("\"");
            if (i < selectedAttributes.size() - 1) queryBuilder.append(", ");
        }
        queryBuilder.append(" FROM ").append("\"").append(tableName).append("\"");
        String query = queryBuilder.toString();

        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
                getConnection().prepareStatement(query), query, false)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String[] row = new String[selectedAttributes.size()];
                for (int i = 0; i < selectedAttributes.size(); i++) {
                    Object value = rs.getObject(selectedAttributes.get(i));
                    row[i] = (value != null) ? value.toString() : "NULL";
                }
                results.add(row);
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
        }

        return results;
    }
}






//public class ProjectionOps extends DatabaseConnectionHandler {
//    private static final String EXCEPTION_TAG = "[EXCEPTION]";
//
//    public ProjectionOps(Connection connection) {
//        super();
//        this.connection = connection;
//    }
//
//    /**
//     * Get all table names dynamically from the database.
//     */
//    public List<String> getAllTableNames() {
//        List<String> tableNames = new ArrayList<>();
//
//        try {
//            DatabaseMetaData metaData = getConnection().getMetaData();
//            ResultSet tables = metaData.getTables(null, null, "%", new String[]{"TABLE"});
//
//            while (tables.next()) {
//                String tableName = tables.getString("TABLE_NAME");
//                tableNames.add(tableName);
//            }
//
//            tables.close();
//
//        } catch (SQLException e) {
//            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
//        }
//
//        return tableNames;
//    }
//
//    /**
//     * Get all column names for a specific table dynamically
//     */
//    public List<String> getColumnNames(String tableName) {
//        List<String> columnNames = new ArrayList<>();
//
//        try {
//            DatabaseMetaData metaData = getConnection().getMetaData();
//            ResultSet columns = metaData.getColumns(null, null, tableName, "%");
//
//            while (columns.next()) {
//                String columnName = columns.getString("COLUMN_NAME");
//                columnNames.add(columnName);
//            }
//
//            columns.close();
//
//        } catch (SQLException e) {
//            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
//        }
//
//        return columnNames;
//    }
//
//    /**
//     * Dynamic projection - select specified attributes from specified table
//     * @param tableName The table to project from
//     * @param selectedAttributes List of attribute names to include in projection
//     */
//    public List<String[]> projectAttributes(String tableName, List<String> selectedAttributes) {
//        List<String[]> results = new ArrayList<>();
//
//        if (selectedAttributes == null || selectedAttributes.isEmpty()) {
//            return results;
//        }
//
//        // Build dynamic SELECT query
//        StringBuilder queryBuilder = new StringBuilder("SELECT ");
//        for (int i = 0; i < selectedAttributes.size(); i++) {
//            queryBuilder.append(selectedAttributes.get(i));
//            if (i < selectedAttributes.size() - 1) {
//                queryBuilder.append(", ");
//            }
//        }
//        queryBuilder.append(" FROM ").append(tableName);
//
//        String query = queryBuilder.toString();
//
//        try (PrintablePreparedStatement ps = new PrintablePreparedStatement(
//                getConnection().prepareStatement(query), query, false)) {
//
//            ResultSet rs = ps.executeQuery();
//
//            while (rs.next()) {
//                String[] row = new String[selectedAttributes.size()];
//                for (int i = 0; i < selectedAttributes.size(); i++) {
//                    Object value = rs.getObject(selectedAttributes.get(i));
//                    row[i] = (value != null) ? value.toString() : "NULL";
//                }
//                results.add(row);
//            }
//
//            rs.close();
//
//        } catch (SQLException e) {
//            System.out.println(EXCEPTION_TAG + " " + e.getMessage());
//        }
//
//        return results;
//    }
//}