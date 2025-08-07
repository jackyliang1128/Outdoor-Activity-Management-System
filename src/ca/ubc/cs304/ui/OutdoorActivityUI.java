package ca.ubc.cs304.ui;

import ca.ubc.cs304.database.*;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import ca.ubc.cs304.model.*;

public class OutdoorActivityUI extends JFrame {
    private JTabbedPane tabbedPane;
    private DefaultTableModel trailTableModel;
    private DefaultTableModel photographerTableModel;
    private DefaultTableModel reviewTableModel;
    private DefaultTableModel photoTableModel;

    private DefaultTableModel weatherTableModel;
    private DefaultTableModel camperTableModel;
    private DefaultTableModel locationTableModel;

    private DefaultTableModel cameraTableModel;
    private DefaultTableModel hasTableModel;
    private DefaultTableModel hikedTrailTableModel;
    private DefaultTableModel isAtTableModel;
    private DefaultTableModel lengthElevationTimeTableModel;
    private DefaultTableModel sleepsAtTableModel;
    private DefaultTableModel takesTableModel;
    private DefaultTableModel tempHumidityLocationTableModel;
    private DefaultTableModel trailUSPTableModel;

    private DatabaseConnectionHandler dbOperations;

    public OutdoorActivityUI(DatabaseConnectionHandler dbHandler) {
        initializeUI();
        this.dbOperations = dbHandler;

//        CreateOps createOps = new CreateOps(dbOperations.getConnection());
    }

    private void initializeUI() {
        setTitle("Outdoor Activity Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Trails", createTrailPanel());
        tabbedPane.addTab("Photographers", createPhotographerPanel());
        tabbedPane.addTab("Campers", createCamperPanel());
        tabbedPane.addTab("Reviews", createReviewPanel());
        tabbedPane.addTab("Photos", createPhotoPanel());
        tabbedPane.addTab("Weather", createWeatherPanel());
        tabbedPane.addTab("Locations", createLocationPanel());

        tabbedPane.addTab("Camera", createCameraPanel());
        tabbedPane.addTab("Has", createHasPanel());
        tabbedPane.addTab("HikedTrail", createHikedTrailPanel());
        tabbedPane.addTab("IsAt", createIsAtPanel());
        tabbedPane.addTab("LengthElevationTime", createLengthElevationTimePanel());
        tabbedPane.addTab("SleepsAt", createSleepsAtPanel());
        tabbedPane.addTab("Takes", createTakesPanel());
        tabbedPane.addTab("TempHumidityLocation", createTempHumidityLocationPanel());
        tabbedPane.addTab("TrailUSP", createTrailUSPPanel());

        tabbedPane.addTab("SQL Developer", createSQLDeveloperPanel());

        add(tabbedPane, BorderLayout.CENTER);

        createMenuBar();

        setSize(1400, 900);
        setLocationRelativeTo(null);
    }

    private JPanel createSQLDeveloperPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel sqlInputPanel = new JPanel(new BorderLayout());
        sqlInputPanel.setBorder(new TitledBorder("SQL Command Input"));

        JTextArea sqlTextArea = new JTextArea(10, 80);
        sqlTextArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        sqlTextArea.setLineWrap(true);
        sqlTextArea.setWrapStyleWord(false);
        sqlTextArea.setText("-- Enter your SQL commands here\n");

        JScrollPane sqlScrollPane = new JScrollPane(sqlTextArea);
        sqlScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        sqlScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

        sqlInputPanel.add(sqlScrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton submitButton = new JButton("Submit SQL");
        submitButton.setBackground(new Color(0, 150, 0));
        submitButton.setForeground(Color.WHITE);
        submitButton.setFont(submitButton.getFont().deriveFont(Font.BOLD));
        buttonPanel.add(submitButton);
        sqlInputPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Output area
        JTextArea outputArea = new JTextArea(12, 80);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        outputArea.setEditable(false);
        JScrollPane outputScrollPane = new JScrollPane(outputArea);
        outputScrollPane.setBorder(new TitledBorder("SQL Output"));

        // Add action listener
        submitButton.addActionListener(e -> {
            String sql = sqlTextArea.getText().trim();
            if (!sql.isEmpty()) {
                DevOps devOps = new DevOps(dbOperations.getConnection());
                String result = devOps.sqlQuery(sql);
                outputArea.setText(result);
            } else {
                JOptionPane.showMessageDialog(this, "Please enter an SQL command.", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        });

        panel.add(sqlInputPanel, BorderLayout.NORTH);
        panel.add(outputScrollPane, BorderLayout.CENTER);

        return panel;
    }



    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");

        fileMenu.add(exitItem);

        menuBar.add(fileMenu);

        JMenu developerMenu = new JMenu("Developer");
        JMenuItem sqlConsoleItem = new JMenuItem("Open SQL Console");
        developerMenu.add(sqlConsoleItem);
        menuBar.add(developerMenu);

        JMenu joinMenu = new JMenu("Join");
        JMenuItem openJoinItem = new JMenuItem("Open Join Panel");
        joinMenu.add(openJoinItem);
        menuBar.add(joinMenu);

        JMenu projectionMenu = new JMenu("Filter");
        JMenuItem openProjectionItem = new JMenuItem("Open Filter Panel");
        projectionMenu.add(openProjectionItem);
        menuBar.add(projectionMenu);

        JMenu aggregationMenu = new JMenu("Aggregation");
        JMenuItem openAggregationItem = new JMenuItem("Open Aggregation Panel");
        aggregationMenu.add(openAggregationItem);
        menuBar.add(aggregationMenu);

        JMenu divisionMenu = new JMenu("Division");
        JMenuItem openDivisionItem = new JMenuItem("Open Division Panel");
        divisionMenu.add(openDivisionItem);
        menuBar.add(divisionMenu);

        JMenu selectionMenu = new JMenu("Selection");
        JMenuItem openSelectionItem = new JMenuItem("Open Selection Panel");
        selectionMenu.add(openSelectionItem);
        menuBar.add(selectionMenu);

        setJMenuBar(menuBar);

        exitItem.addActionListener(e -> System.exit(0));

        openJoinItem.addActionListener(e -> openJoinDialog());
        openProjectionItem.addActionListener(e -> openProjectionDialog());
        openAggregationItem.addActionListener(e -> openAggregationDialog());
        openDivisionItem.addActionListener(e -> openDivisionDialog());
        openSelectionItem.addActionListener(e -> openSelectionDialog());


        sqlConsoleItem.addActionListener(e -> tabbedPane.setSelectedIndex(tabbedPane.getTabCount() - 1)); // Select SQL Developer tab

    }


    private JPanel createTrailPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Trail Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField trailIdField = new JTextField(10);
        JTextField nameField = new JTextField(20);
        JTextField lengthField = new JTextField(10);
        JTextField elevationField = new JTextField(10);
        JTextField difficultyField = new JTextField(15);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Trail ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(trailIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Length (km)"), gbc);
        gbc.gridx = 1;
        formPanel.add(lengthField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Elevation (m):"), gbc);
        gbc.gridx = 1;
        formPanel.add(elevationField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Difficulty (0-5)"), gbc);
        gbc.gridx = 1;
        formPanel.add(difficultyField, gbc);
        gbc.gridx = 0;
        gbc.gridy = 5;

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Trail");
        JButton updateButton = new JButton("Update Trail");
        JButton deleteButton = new JButton("Delete Trail");
        // JButton clearButton = new JButton("Clear");
        // JButton viewDetailsButton = new JButton("View Length/Elevation Details");
        JButton loadTableButton = new JButton("Load Trails");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        // buttonPanel.add(clearButton);
        // buttonPanel.add(viewDetailsButton);
        buttonPanel.add(loadTableButton);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] trailColumns = { "Trail ID", "Name", "Length", "Elevation", "Difficulty" };
        trailTableModel = new DefaultTableModel(trailColumns, 0);
        JTable trailTable = new JTable(trailTableModel);
        JScrollPane trailScrollPane = new JScrollPane(trailTable);
        trailScrollPane.setBorder(new TitledBorder("Trails List"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadTrails(trailTableModel);
        });

        updateButton.addActionListener(e -> {
            showTrailUpdateDialog(dbOperations.getConnection());
        });

        addButton.addActionListener(e -> {
            InsertOps insertOps = new InsertOps(dbOperations.getConnection());
            boolean inserted = insertOps.insertTrail(new Trail(
                    Integer.parseInt(trailIdField.getText()),
                    nameField.getText(),
                    Integer.parseInt(lengthField.getText()),
                    Integer.parseInt(elevationField.getText()),
                    Integer.parseInt(difficultyField.getText())));
            if (inserted) {
                JOptionPane.showMessageDialog(this, "Trail added successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadTrails(trailTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add trail.");
            }
            // System.out.println(dbOperations.getConnection() != null);
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteTrail(Integer.parseInt(trailIdField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Trail deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadTrails(trailTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete trail.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(trailScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createPhotographerPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Photographer Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField photographerIdField = new JTextField(10);
        JTextField nameField = new JTextField(20);
        JTextField experienceField = new JTextField(20);
        JTextField trailsField = new JTextField(10);
        JTextField distanceField = new JTextField(10);
        JTextField phoneField = new JTextField(15);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Photographer ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(photographerIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Experience:"), gbc);
        gbc.gridx = 1;
        formPanel.add(experienceField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Number Trails Hiked:"), gbc);
        gbc.gridx = 1;
        formPanel.add(trailsField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Distance Hiked:"), gbc);
        gbc.gridx = 1;
        formPanel.add(distanceField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        formPanel.add(phoneField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Photographer");
        JButton updateButton = new JButton("Update Photographer");
        JButton deleteButton = new JButton("Delete Photographer");
        JButton loadTableButton = new JButton("Load Photographer");
        // JButton clearButton = new JButton("Clear");
        // JButton viewCamerasButton = new JButton("View Cameras");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);
        // buttonPanel.add(viewCamerasButton);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] photographerColumns = { "ID", "Name", "Experience", "Number Trails Hiked", "Distance Hiked", "Phone" };
        photographerTableModel = new DefaultTableModel(photographerColumns, 0);
        JTable photographerTable = new JTable(photographerTableModel);
        JScrollPane photographerScrollPane = new JScrollPane(photographerTable);
        photographerScrollPane.setBorder(new TitledBorder("Photographers List"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadPhotographer(photographerTableModel);
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                boolean inserted = insertOps.insertPhotographer(new Photographer(
                        Integer.parseInt(photographerIdField.getText()),
                        nameField.getText(),
                        experienceField.getText(),
                        Integer.parseInt(trailsField.getText()),
                        Float.parseFloat(distanceField.getText()),
                        phoneField.getText()));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "Photographer inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadPhotographer(photographerTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert Photographer");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deletePhotographer(Integer.parseInt(photographerIdField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Photographer deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadPhotographer(photographerTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Photographer.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(photographerScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createCamperPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Camper Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField camperIdField = new JTextField(10);
        JTextField nameField = new JTextField(20);
        JTextField tentCapacityField = new JTextField(10);
        JTextField trailsField = new JTextField(10);
        JTextField distanceField = new JTextField(10);
        JTextField phoneField = new JTextField(15);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Camper ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(camperIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Tent Type:"), gbc);
        gbc.gridx = 1;
        formPanel.add(tentCapacityField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Number Trails Hiked:"), gbc);
        gbc.gridx = 1;
        formPanel.add(trailsField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Distance Hiked:"), gbc);
        gbc.gridx = 1;
        formPanel.add(distanceField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        formPanel.add(phoneField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Camper");
        JButton updateButton = new JButton("Update Camper");
        JButton deleteButton = new JButton("Delete Camper");
        JButton loadTableButton = new JButton("Load Camper");
        // JButton clearButton = new JButton("Clear");
        // JButton viewSleepingButton = new JButton("View Sleeping Locations");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);
        // buttonPanel.add(viewSleepingButton);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] camperColumns = { "ID", "Name", "Tent Type:", "Number Trails Hiked", "Distance Hiked", "Phone" };
        camperTableModel = new DefaultTableModel(camperColumns, 0);
        JTable camperTable = new JTable(camperTableModel);
        JScrollPane camperScrollPane = new JScrollPane(camperTable);
        camperScrollPane.setBorder(new TitledBorder("Campers List"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadCamper(camperTableModel);
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                boolean inserted = insertOps.insertCamper(new Camper(
                        Integer.parseInt(camperIdField.getText()),
                        nameField.getText(),
                        tentCapacityField.getText(),
                        Integer.parseInt(trailsField.getText()),
                        Float.parseFloat(distanceField.getText()),
                        phoneField.getText()));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "Camper inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadCamper(camperTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert Camper");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteCamper(Integer.parseInt(camperIdField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Camper deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadCamper(camperTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Camper.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(camperScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createReviewPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Review Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField reviewIdField = new JTextField(10);
        JTextField titleField = new JTextField(30);
        JTextArea bodyArea = new JTextArea(4, 30);
        JTextField camperIdfField = new JTextField(10);
        JTextField timeStampField = new JTextField(20);
        bodyArea.setLineWrap(true);
        JSpinner scoreSpinner = new JSpinner(new SpinnerNumberModel(5, 1, 10, 1));
        JTextField trailIdField = new JTextField(10);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Review ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(reviewIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1;
        formPanel.add(titleField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Review Body:"), gbc);
        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.BOTH;
        formPanel.add(new JScrollPane(bodyArea), gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Camper ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(camperIdfField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Timestamp (yyyy-mm-dd hh:mm:ss):"), gbc);
        gbc.gridx = 1;
        formPanel.add(timeStampField, gbc);

        gbc.fill = GridBagConstraints.NONE;
        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(new JLabel("Score (1-10):"), gbc);
        gbc.gridx = 1;
        formPanel.add(scoreSpinner, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        formPanel.add(new JLabel("Trail ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(trailIdField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Review");
        JButton updateButton = new JButton("Update Review");
        JButton deleteButton = new JButton("Delete Review");
        JButton loadTableButton = new JButton("Load Review");
        // JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] reviewColumns = { "Review ID", "Title", "Body", "Camper ID", "Score", "Trail ID", "timeStamp" };
        reviewTableModel = new DefaultTableModel(reviewColumns, 0);
        JTable reviewTable = new JTable(reviewTableModel);
        JScrollPane reviewScrollPane = new JScrollPane(reviewTable);
        reviewScrollPane.setBorder(new TitledBorder("Reviews List"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadReview(reviewTableModel);
        });

        updateButton.addActionListener(e -> {
            showReviewUpdateDialog(dbOperations.getConnection());
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                boolean inserted = insertOps.insertReview(new Review(
                        Integer.parseInt(reviewIdField.getText()),
                        titleField.getText(),
                        bodyArea.getText(),
                        Integer.parseInt(camperIdfField.getText()),
                        Timestamp.valueOf(timeStampField.getText()),
                        Integer.parseInt(trailIdField.getText()),
                        (Integer) scoreSpinner.getValue()));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "Review inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadReview(reviewTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert Review");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteReview(Integer.parseInt(reviewIdField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Review deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadReview(reviewTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Review.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(reviewScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createPhotoPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Photo Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField photoIdField = new JTextField(10);
        JTextField uploadDateField = new JTextField(15);
        JTextField fValueField = new JTextField(10);
        JTextField resXField = new JTextField(10);
        JTextField resYField = new JTextField(10);
        JTextField isoField = new JTextField(10);
        JTextField latitudeField = new JTextField(10);
        JTextField longitudeField = new JTextField(10);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Photo ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(photoIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Upload Date (yyyy-mm-dd):"), gbc);
        gbc.gridx = 1;
        formPanel.add(uploadDateField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("F-Value:"), gbc);
        gbc.gridx = 1;
        formPanel.add(fValueField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Resolution X:"), gbc);
        gbc.gridx = 1;
        formPanel.add(resXField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Resolution Y:"), gbc);
        gbc.gridx = 1;
        formPanel.add(resYField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(new JLabel("ISO:"), gbc);
        gbc.gridx = 1;
        formPanel.add(isoField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        formPanel.add(new JLabel("Latitude:"), gbc);
        gbc.gridx = 1;
        formPanel.add(latitudeField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 7;
        formPanel.add(new JLabel("Longitude:"), gbc);
        gbc.gridx = 1;
        formPanel.add(longitudeField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Photo");
        JButton viewButton = new JButton("View Photo");
        JButton deleteButton = new JButton("Delete Photo");
        JButton loadTableButton = new JButton("Load Photo");
        // JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] photoColumns = { "Photo ID", "Latitude", "Longitude", "ResX", "ResY", "ISO", "F-Value", "Upload Date" };
        photoTableModel = new DefaultTableModel(photoColumns, 0);
        JTable photoTable = new JTable(photoTableModel);
        JScrollPane photoScrollPane = new JScrollPane(photoTable);
        photoScrollPane.setBorder(new TitledBorder("Photos List"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadPhotoOf(photoTableModel);
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                boolean inserted = insertOps.insertPhotoOf(new PhotoOf(
                        Integer.parseInt(photoIdField.getText()),
                        Float.parseFloat(latitudeField.getText()),
                        Float.parseFloat(longitudeField.getText()),
                        Integer.parseInt(resXField.getText()),
                        Integer.parseInt(resYField.getText()),
                        Integer.parseInt(isoField.getText()),
                        Float.parseFloat(fValueField.getText()),
                        Date.valueOf(uploadDateField.getText())
                        ));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "Photo Of inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadPhotoOf(photoTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert Photo");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deletePhotoOf(Integer.parseInt(photoIdField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Photo deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadPhotoOf(photoTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Photo.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(photoScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createWeatherPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Weather Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField weatherIdField = new JTextField(10);
        JTextField longitudeField = new JTextField(10);
        JTextField tempField = new JTextField(10);
        JTextField humidtyField = new JTextField(10);
        JTextField timeField = new JTextField(15);


        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Weather ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(weatherIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Longitude:"), gbc);
        gbc.gridx = 1;
        formPanel.add(longitudeField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Temp:"), gbc);
        gbc.gridx = 1;
        formPanel.add(tempField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Humidty:"), gbc);
        gbc.gridx = 1;
        formPanel.add(humidtyField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Time (yyyy-mm-dd):"), gbc);
        gbc.gridx = 1;
        formPanel.add(timeField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Weather Data");
        // JButton viewTempHumidityButton = new JButton("View Temp/Humidity Details");
        JButton deleteButton = new JButton("Delete Weather");
        JButton loadTableButton = new JButton("Load Weather");
        // JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        // buttonPanel.add(viewTempHumidityButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] weatherColumns = { "Weather ID", "Longitude", "Temp", "Humidity", "Time" };
        weatherTableModel = new DefaultTableModel(weatherColumns, 0);
        JTable weatherTable = new JTable(weatherTableModel);
        JScrollPane weatherScrollPane = new JScrollPane(weatherTable);
        weatherScrollPane.setBorder(new TitledBorder("Weather Data"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadWeatherInfo(weatherTableModel);
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                boolean inserted = insertOps.insertWeatherInfo(new WeatherInfo(
                        Integer.parseInt(weatherIdField.getText()),
                        Float.parseFloat(longitudeField.getText()),
                        Float.parseFloat(tempField.getText()),
                        Integer.parseInt(humidtyField.getText()),
                        Date.valueOf(timeField.getText())
                        ));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "Weather inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadWeatherInfo(weatherTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert Weather");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteWeatherInfo(Integer.parseInt(weatherIdField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Weather deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadWeatherInfo(weatherTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Weather.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(weatherScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createLocationPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Location Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // JTextField locationIdField = new JTextField(10);
        JTextField nameField = new JTextField(20);
        JTextField latitudeField = new JTextField(15);
        JTextField longitudeField = new JTextField(15);

        // gbc.gridx = 0;
        // gbc.gridy = 0;
        // gbc.anchor = GridBagConstraints.WEST;
        // formPanel.add(new JLabel("Location ID:"), gbc);
        // gbc.gridx = 1;
        // formPanel.add(locationIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Latitude:"), gbc);
        gbc.gridx = 1;
        formPanel.add(latitudeField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Longitude:"), gbc);
        gbc.gridx = 1;
        formPanel.add(longitudeField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Location");
        JButton updateButton = new JButton("Update Location");
        JButton deleteButton = new JButton("Delete Location");
        JButton loadTableButton = new JButton("Load Location");
        // JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] locationColumns = { "Name", "Latitude", "Longitude" };
        locationTableModel = new DefaultTableModel(locationColumns, 0);
        JTable locationTable = new JTable(locationTableModel);
        JScrollPane locationScrollPane = new JScrollPane(locationTable);
        locationScrollPane.setBorder(new TitledBorder("Locations List"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadLocation(locationTableModel);
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                boolean inserted = insertOps.insertLocation(new Location(
                        Float.parseFloat(latitudeField.getText()),
                        Float.parseFloat(longitudeField.getText()),
                        nameField.getText()
                        ));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "Location inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadLocation(locationTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert Location");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteLocation(Float.parseFloat(latitudeField.getText()), Float.parseFloat(longitudeField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Location deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadLocation(locationTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Location.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(locationScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private Component createCameraPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Camera Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField cameraIdField = new JTextField(10);
        JTextField brandField = new JTextField(20);
        JTextField modelField = new JTextField(10);
        JTextField resolutionField = new JTextField(10);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Camera ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(cameraIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Brand:"), gbc);
        gbc.gridx = 1;
        formPanel.add(brandField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Model:"), gbc);
        gbc.gridx = 1;
        formPanel.add(modelField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Resolution"), gbc);
        gbc.gridx = 1;
        formPanel.add(resolutionField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Camera");
        JButton updateButton = new JButton("Update Camera");
        JButton deleteButton = new JButton("Delete Camera");
        // JButton clearButton = new JButton("Clear");
        JButton loadTableButton = new JButton("Load Camera");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        // buttonPanel.add(clearButton);
        buttonPanel.add(loadTableButton);

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] cameraColumns = { "Camera ID", "Brand", "Model", "Resolution" };
        cameraTableModel = new DefaultTableModel(cameraColumns, 0);
        JTable cameraTable = new JTable(cameraTableModel);
        JScrollPane cameraScrollPane = new JScrollPane(cameraTable);
        cameraScrollPane.setBorder(new TitledBorder("Camera List"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadCamera(cameraTableModel);
        });

        addButton.addActionListener(e -> {
            InsertOps insertOps = new InsertOps(dbOperations.getConnection());
            boolean inserted = insertOps.insertCamera(new Camera(
                    Integer.parseInt(cameraIdField.getText()),
                    brandField.getText(),
                    modelField.getText(),
                    resolutionField.getText()

            ));
            if (inserted) {
                JOptionPane.showMessageDialog(this, "Camera added successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadCamera(cameraTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add camera.");
            }
            // System.out.println(dbOperations.getConnection() != null);
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteCamera(Integer.parseInt(cameraIdField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Camera deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadCamera(cameraTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Camera.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(cameraScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private Component createHasPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Photographer-Camera Ownership"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField photographerIdField = new JTextField(10);
        JTextField cameraIdField = new JTextField(10);
        JTextField purchaseDateField = new JTextField(15); // Expecting yyyy-mm-dd

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Photographer ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(photographerIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Camera ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(cameraIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Purchase Date (yyyy-mm-dd):"), gbc);
        gbc.gridx = 1;
        formPanel.add(purchaseDateField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Ownership");
        JButton updateButton = new JButton("Update Ownership");
        JButton deleteButton = new JButton("Delete Ownership");
        JButton loadTableButton = new JButton("Load Ownerships");
        // JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] hasColumns = { "Photographer ID", "Camera ID", "Purchase Date" };
        hasTableModel = new DefaultTableModel(hasColumns, 0);
        JTable hasTable = new JTable(hasTableModel);
        JScrollPane hasScrollPane = new JScrollPane(hasTable);
        hasScrollPane.setBorder(new TitledBorder("Ownerships"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadHas(hasTableModel);
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                Date purchaseDate = Date.valueOf(purchaseDateField.getText());
                boolean inserted = insertOps.insertHas(new Has(
                        Integer.parseInt(photographerIdField.getText()),
                        Integer.parseInt(cameraIdField.getText()),
                        purchaseDate));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "Ownership inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadHas(hasTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert ownership.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteHas(Integer.parseInt(photographerIdField.getText()), Integer.parseInt(cameraIdField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Ownership deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadHas(hasTableModel);;
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Ownership.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(hasScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private Component createHikedTrailPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Camper Hiked Trail"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField camperIdField = new JTextField(10);
        JTextField trailIdField = new JTextField(10);
        JTextField timeTakenField = new JTextField(15);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Camper ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(camperIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Trail ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(trailIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Time Taken (min):"), gbc);
        gbc.gridx = 1;
        formPanel.add(timeTakenField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Hiked Trail");
        JButton updateButton = new JButton("Update Hiked Trail");
        JButton deleteButton = new JButton("Delete Hiked Trail");
        JButton loadTableButton = new JButton("Load Hiked Trail");
        // JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] hikedTrailColumns = { "Camper ID", "Trail ID", "Time Taken" };
        hikedTrailTableModel = new DefaultTableModel(hikedTrailColumns, 0);
        JTable hikedTrailTable = new JTable(hikedTrailTableModel);
        JScrollPane hikedTrailScrollPane = new JScrollPane(hikedTrailTable);
        hikedTrailScrollPane.setBorder(new TitledBorder("Camper Hiked Trail"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadHikedTrail(hikedTrailTableModel);
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                boolean inserted = insertOps.insertHikedTrail(new HikedTrail(
                        Integer.parseInt(camperIdField.getText()),
                        Integer.parseInt(trailIdField.getText()),
                        Float.parseFloat(timeTakenField.getText())));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "Hiked Trail inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadHikedTrail(hikedTrailTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert Hiked Trail.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteHikedTrail(Integer.parseInt(camperIdField.getText()), Integer.parseInt(trailIdField.getText()), Time.valueOf(timeTakenField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Hiked Trails deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadHikedTrail(hikedTrailTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Hiked Trails.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(hikedTrailScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private Component createIsAtPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Trail is at Location"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField trailIdField = new JTextField(10);
        JTextField latitudeField = new JTextField(10);
        JTextField longitudeField = new JTextField(15);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Trail ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(trailIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Latitude:"), gbc);
        gbc.gridx = 1;
        formPanel.add(latitudeField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Longitude"), gbc);
        gbc.gridx = 1;
        formPanel.add(longitudeField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Trail Location");
        JButton updateButton = new JButton("Update Trail Location");
        JButton deleteButton = new JButton("Delete Trail Location");
        JButton loadTableButton = new JButton("Load Trail Location");
        // JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] isAtColumns = { "Trail ID", "Latitude", "Longitude" };
        isAtTableModel = new DefaultTableModel(isAtColumns, 0);
        JTable isAtTable = new JTable(isAtTableModel);
        JScrollPane isAtScrollPane = new JScrollPane(isAtTable);
        isAtScrollPane.setBorder(new TitledBorder("Trail is at Location"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadIsAt(isAtTableModel);
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                boolean inserted = insertOps.insertIsAt(new IsAt(
                        Integer.parseInt(trailIdField.getText()),
                        Float.parseFloat(latitudeField.getText()),
                        Float.parseFloat(longitudeField.getText())));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "Trail is at Location inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadIsAt(isAtTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert Trail is at Location.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteIsAt(Integer.parseInt(trailIdField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Trail is at Location deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadIsAt(isAtTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Trail is at Location.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(isAtScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private Component createLengthElevationTimePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Length Elevation Time"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField lengthField = new JTextField(10);
        JTextField elevationField = new JTextField(10);
        JTextField timeField = new JTextField(15);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Length:"), gbc);
        gbc.gridx = 1;
        formPanel.add(lengthField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Elevation:"), gbc);
        gbc.gridx = 1;
        formPanel.add(elevationField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Time:"), gbc);
        gbc.gridx = 1;
        formPanel.add(timeField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Length Elevation Time");
        JButton updateButton = new JButton("Update Length Elevation Time");
        JButton deleteButton = new JButton("Delete Length Elevation Time");
        JButton loadTableButton = new JButton("Load Length Elevation Time");
        // JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] lengthElevationTimeColumns = { "Length", "Elevation", "Time" };
        lengthElevationTimeTableModel = new DefaultTableModel(lengthElevationTimeColumns, 0);
        JTable lengthElevationTimeTable = new JTable(lengthElevationTimeTableModel);
        JScrollPane lengthElevationTimeScrollPane = new JScrollPane(lengthElevationTimeTable);
        lengthElevationTimeScrollPane.setBorder(new TitledBorder("length Elevation Time"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadLengthElevationTime(lengthElevationTimeTableModel);
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                boolean inserted = insertOps.insertLengthElevationTime(new LengthElevationTime(
                        Integer.parseInt(lengthField.getText()),
                        Integer.parseInt(elevationField.getText()),
                        Integer.parseInt(timeField.getText())));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "Length Elevation Time inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadLengthElevationTime(lengthElevationTimeTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert Length Elevation Time.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteLengthElevationTime(Integer.parseInt(lengthField.getText()), Integer.parseInt(elevationField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Length Elevation Time is at Location deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadLengthElevationTime(lengthElevationTimeTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Length Elevation Time.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(lengthElevationTimeScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private Component createSleepsAtPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Camper Sleeps At Location"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField camperIdField = new JTextField(10);
        JTextField latitudeField = new JTextField(10);
        JTextField longitudeField = new JTextField(10);
        JTextField checkInDateField = new JTextField(15); // Expecting yyyy-mm-dd
        JTextField checkOutDateField = new JTextField(15); // Expecting yyyy-mm-dd

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Camper ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(camperIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Latitude:"), gbc);
        gbc.gridx = 1;
        formPanel.add(latitudeField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Longitude:"), gbc);
        gbc.gridx = 1;
        formPanel.add(longitudeField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Check In Date (yyyy-mm-dd):"), gbc);
        gbc.gridx = 1;
        formPanel.add(checkInDateField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Check Out Date (yyyy-mm-dd):"), gbc);
        gbc.gridx = 1;
        formPanel.add(checkOutDateField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Camper Sleeps At");
        JButton updateButton = new JButton("Update Camper Sleeps At");
        JButton deleteButton = new JButton("Delete Camper Sleeps At");
        JButton loadTableButton = new JButton("Load Camper Sleeps At");
        // JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] sleepsAtColumns = { "Camper ID", "Latitude ID", "Longitude", "Check In Date", "Check Out Date" };
        sleepsAtTableModel = new DefaultTableModel(sleepsAtColumns, 0);
        JTable sleepsAtTable = new JTable(sleepsAtTableModel);
        JScrollPane sleepsAtScrollPane = new JScrollPane(sleepsAtTable);
        sleepsAtScrollPane.setBorder(new TitledBorder("Camper Sleeps At"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadSleepsAt(sleepsAtTableModel);
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                Date checkInDate = Date.valueOf(checkInDateField.getText());
                Date checkOutDate = Date.valueOf(checkOutDateField.getText());

                boolean inserted = insertOps.insertSleepsAt(new SleepsAt(
                        Integer.parseInt(camperIdField.getText()),
                        Float.parseFloat(latitudeField.getText()),
                        Float.parseFloat(longitudeField.getText()),
                        checkInDate,
                        checkOutDate));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "Camper Sleeps At inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadSleepsAt(sleepsAtTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert Camper Sleeps At.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteSleepsAt(Integer.parseInt(camperIdField.getText()), Float.parseFloat(latitudeField.getText()), Float.parseFloat(longitudeField.getText()), Date.valueOf(checkInDateField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Camper Sleeps at Location deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadSleepsAt(sleepsAtTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Camper Sleeps at Location.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(sleepsAtScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private Component createTakesPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Photographer Takes Photo"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField photographerIdField = new JTextField(10);
        JTextField photoIdField = new JTextField(10);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("PhotographerID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(photographerIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("PhotoID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(photoIdField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Photographer Takes Photo");
        JButton updateButton = new JButton("Update Photographer Takes Photo");
        JButton deleteButton = new JButton("Delete Photographer Takes Photo");
        JButton loadTableButton = new JButton("Load Photographer Takes Photo");
        // JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] takesColumns = { "PhotographerID", "PhotoID" };
        takesTableModel = new DefaultTableModel(takesColumns, 0);
        JTable takesTimeTable = new JTable(takesTableModel);
        JScrollPane takesScrollPane = new JScrollPane(takesTimeTable);
        takesScrollPane.setBorder(new TitledBorder("Photographer Takes Photo"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadTakes(takesTableModel);
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                boolean inserted = insertOps.insertTakes(new Takes(
                        Integer.parseInt(photographerIdField.getText()),
                        Integer.parseInt(photoIdField.getText())));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "Photographer Takes Photo inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadTakes(takesTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert Photographer Takes Photo.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteTakes(Integer.parseInt(photoIdField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Photo taken by Photographer deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadTakes(takesTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Photo taken by Photographer.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(takesScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private Component createTempHumidityLocationPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("Temp Humidity Location"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField tempField = new JTextField(10);
        JTextField humidityField = new JTextField(10);
        JTextField latitudeField = new JTextField(15);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Temp:"), gbc);
        gbc.gridx = 1;
        formPanel.add(tempField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Humidity:"), gbc);
        gbc.gridx = 1;
        formPanel.add(humidityField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Latitude:"), gbc);
        gbc.gridx = 1;
        formPanel.add(latitudeField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Temp Humidity Location");
        JButton updateButton = new JButton("Update Temp Humidity Location");
        JButton deleteButton = new JButton("Delete Temp Humidity Location");
        JButton loadTableButton = new JButton("Load Temp Humidity Location");
        // JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] tempHumidityLocationColumns = { "Temp", "Humidity", "Latitude" };
        tempHumidityLocationTableModel = new DefaultTableModel(tempHumidityLocationColumns, 0);
        JTable tempHumidityLocationTable = new JTable(tempHumidityLocationTableModel);
        JScrollPane tempHumidityLocationScrollPane = new JScrollPane(tempHumidityLocationTable);
        tempHumidityLocationScrollPane.setBorder(new TitledBorder("Temp Humidity Location"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadTempHumidityLocation(tempHumidityLocationTableModel);
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                boolean inserted = insertOps.insertTempHumidityLocation(new TempHumidityLocation(
                        Float.parseFloat(tempField.getText()),
                        Integer.parseInt(humidityField.getText()),
                        Float.parseFloat(latitudeField.getText())));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "Temp Humidity Location inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadTempHumidityLocation(tempHumidityLocationTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert Temp Humidity Location.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteTempHumidityLocation(Float.parseFloat(tempField.getText()), Integer.parseInt(humidityField.getText()));
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Temp Humidity Location deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadTempHumidityLocation(tempHumidityLocationTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete Temp Humidity Location.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(tempHumidityLocationScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private Component createTrailUSPPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(new TitledBorder("TrailUSP"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JTextField trailIdField = new JTextField(10);
        JTextField tagNameField = new JTextField(10);
        JTextField descriptionField = new JTextField(30);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("TrailID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(trailIdField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("TagName:"), gbc);
        gbc.gridx = 1;
        formPanel.add(tagNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        formPanel.add(descriptionField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add TrailUSP");
        JButton updateButton = new JButton("Update TrailUSP");
        JButton deleteButton = new JButton("Delete TrailUSP");
        JButton loadTableButton = new JButton("Load TrailUSP");
        // JButton clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(loadTableButton);
        // buttonPanel.add(clearButton);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        String[] trailUSPColumns = { "TrailID", "tagName", "description" };
        trailUSPTableModel = new DefaultTableModel(trailUSPColumns, 0);
        JTable trailUSPTable = new JTable(trailUSPTableModel);
        JScrollPane trailUSPScrollPane = new JScrollPane(trailUSPTable);
        trailUSPScrollPane.setBorder(new TitledBorder("TrailUSP"));

        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadTrailUSP(trailUSPTableModel);
        });

        addButton.addActionListener(e -> {
            try {
                InsertOps insertOps = new InsertOps(dbOperations.getConnection());
                boolean inserted = insertOps.insertTrailUSP(new TrailUSP(
                        descriptionField.getText(),
                        tagNameField.getText(),
                        Integer.parseInt(trailIdField.getText())));

                if (inserted) {
                    JOptionPane.showMessageDialog(this, "TrailUSP inserted successfully.");
                    new LoadOps(dbOperations.getConnection()).loadTrailUSP(trailUSPTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to insert TrailUSP");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        deleteButton.addActionListener(e -> {
            DeleteOps deleteOps = new DeleteOps(dbOperations.getConnection());
            boolean deleted = deleteOps.deleteTrailUSP(Integer.parseInt(trailIdField.getText()), tagNameField.getText());
            if (deleted) {
                JOptionPane.showMessageDialog(this, "TrailUSP deleted successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadTrailUSP(trailUSPTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete TrailUSP.");
            }
        });

        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(trailUSPScrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void openProjectionDialog() {
        JDialog dialog = new JDialog(this, "Filter", true);
        dialog.setSize(600, 500);
        dialog.setLayout(new BorderLayout());

        ProjectionOps projectionOps = new ProjectionOps(dbOperations.getConnection());

        // Top: Table selection
        List<String> tableNames = projectionOps.getAllTableNames();
        JComboBox<String> tableComboBox = new JComboBox<>(tableNames.toArray(new String[0]));

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Select Table:"));
        topPanel.add(tableComboBox);
        dialog.add(topPanel, BorderLayout.NORTH);

        // Center: Column checkboxes
        JPanel columnPanel = new JPanel();
        columnPanel.setLayout(new BoxLayout(columnPanel, BoxLayout.Y_AXIS));
        JScrollPane columnScroll = new JScrollPane(columnPanel);
        dialog.add(columnScroll, BorderLayout.CENTER);

        // Bottom: Project button + result table
        JButton projectButton = new JButton("Filter");
        JTable resultTable = new JTable(new DefaultTableModel());
        JScrollPane resultScroll = new JScrollPane(resultTable);
        resultScroll.setBorder(new TitledBorder("Filter Result"));

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(projectButton, BorderLayout.NORTH);
        bottomPanel.add(resultScroll, BorderLayout.CENTER);
        dialog.add(bottomPanel, BorderLayout.SOUTH);

        // Action for table change
        ActionListener tableSelectionListener = e -> {
            columnPanel.removeAll();
            String selectedTable = (String) tableComboBox.getSelectedItem();
            if (selectedTable != null) {
                List<String> columns = projectionOps.getColumnNames(selectedTable);
                for (String col : columns) {
                    JCheckBox cb = new JCheckBox(col);
                    columnPanel.add(cb);
                }
                columnPanel.revalidate();
                columnPanel.repaint();
            }
        };

        tableComboBox.addActionListener(tableSelectionListener);

        // Trigger initial column load
        if (!tableNames.isEmpty()) {
            tableComboBox.setSelectedIndex(0);
            tableSelectionListener.actionPerformed(null);
        }

        // Project button logic
        projectButton.addActionListener(e -> {
            String table = (String) tableComboBox.getSelectedItem();
            if (table == null) return;

            List<String> selectedColumns = new ArrayList<>();
            for (Component comp : columnPanel.getComponents()) {
                if (comp instanceof JCheckBox) {
                    JCheckBox cb = (JCheckBox) comp;
                    if (cb.isSelected()) {
                        selectedColumns.add(cb.getText());
                    }
                }
            }

            if (selectedColumns.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Please select at least one column.");
                return;
            }

            List<String[]> data = projectionOps.projectAttributes(table, selectedColumns);
            DefaultTableModel model = new DefaultTableModel(selectedColumns.toArray(), 0);
            for (String[] row : data) {
                model.addRow(row);
            }
            resultTable.setModel(model);
        });

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void openAggregationDialog() {
        JDialog dialog = new JDialog(this, "Aggregation Panel", true);
        dialog.setSize(700, 500);
        dialog.setLayout(new BorderLayout());

        AggregationOps aggregationOps = new AggregationOps(dbOperations.getConnection());

        // Button panel
        JPanel buttonPanel = new JPanel();
        JButton countTrailsButton = new JButton("Count Trails by Difficulty");
        JButton highAvgScoreButton = new JButton("Trails with High Avg Score");
        JButton avgPhotosButton = new JButton("Avg Photos per Location");

        buttonPanel.add(countTrailsButton);
        buttonPanel.add(highAvgScoreButton);
        buttonPanel.add(avgPhotosButton);

        dialog.add(buttonPanel, BorderLayout.NORTH);

        // Table panel
        JTable resultTable = new JTable(new DefaultTableModel());
        JScrollPane resultScroll = new JScrollPane(resultTable);
        resultScroll.setBorder(new TitledBorder("Aggregation Result"));
        dialog.add(resultScroll, BorderLayout.CENTER);

        // Actions for buttons
        countTrailsButton.addActionListener(e -> {
            List<String[]> data = aggregationOps.countTrailsByDifficulty();
            String[] headers = {"Difficulty", "Trail Count"};
            displayAggregationResults(resultTable, data, headers);
        });

        highAvgScoreButton.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(dialog, "Enter minimum average score (e.g., 3.5):");
            if (input == null) return;

            try {
                double minScore = Double.parseDouble(input);
                List<String[]> data = aggregationOps.getTrailsWithHighAverageScore(minScore);
                String[] headers = {"Trail Name", "Avg Score", "Review Count", "Min Score", "Max Score"};
                displayAggregationResults(resultTable, data, headers);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Invalid number entered.");
            }
        });

        avgPhotosButton.addActionListener(e -> {
            List<String[]> data = aggregationOps.getAveragePhotosPerLocationByPhotographer();
            String[] headers = {"Photographer Name", "Avg Photos per Location", "Locations Visited"};
            displayAggregationResults(resultTable, data, headers);
        });

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void displayAggregationResults(JTable table, List<String[]> data, String[] headers) {
        DefaultTableModel model = new DefaultTableModel(headers, 0);
        for (String[] row : data) {
            model.addRow(row);
        }
        table.setModel(model);
    }

    private void openDivisionDialog() {
        JDialog dialog = new JDialog(this, "Division Panel", true);
        dialog.setSize(700, 500);
        dialog.setLayout(new BorderLayout());

        DivisionOps divisionOps = new DivisionOps(dbOperations.getConnection());

        // Button Panel
        JPanel buttonPanel = new JPanel();
        JButton campersAllTrailsButton = new JButton("Campers Who Hiked All Trails");
        JButton photographersAllLocationsButton = new JButton("Photographers Who Shot All Locations");
        JButton campersSleptAllLocationsButton = new JButton("Campers Who Slept At All Locations");

        buttonPanel.add(campersAllTrailsButton);
        buttonPanel.add(photographersAllLocationsButton);
        buttonPanel.add(campersSleptAllLocationsButton);

        dialog.add(buttonPanel, BorderLayout.NORTH);

        // Result Table Panel
        JTable resultTable = new JTable(new DefaultTableModel());
        JScrollPane resultScroll = new JScrollPane(resultTable);
        resultScroll.setBorder(new TitledBorder("Division Result"));
        dialog.add(resultScroll, BorderLayout.CENTER);

        // Button Actions
        campersAllTrailsButton.addActionListener(e -> {
            List<String[]> data = divisionOps.getCampersWhoHikedAllTrails();
            String[] headers = {"Camper Name", "Camper ID"};
            displayAggregationResults(resultTable, data, headers);
        });

        photographersAllLocationsButton.addActionListener(e -> {
            List<String[]> data = divisionOps.getPhotographersWhoShotAllLocations();
            String[] headers = {"Photographer Name", "Photographer ID"};
            displayAggregationResults(resultTable, data, headers);
        });

        campersSleptAllLocationsButton.addActionListener(e -> {
            List<String[]> data = divisionOps.getCampersWhoSleptAtAllLocations();
            String[] headers = {"Camper Name", "Camper ID"};
            displayAggregationResults(resultTable, data, headers);
        });

        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void openJoinDialog() {
        JDialog joinDialog = new JDialog(this, "Join Queries", true);
        joinDialog.setSize(400, 300);
        joinDialog.setLayout(new BorderLayout());

        JoinOps joinOps = new JoinOps(dbOperations.getConnection());

        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new GridLayout(6, 1, 5, 5));

        JButton campersAtLocationBtn = new JButton("Campers who reviewed trails at a location");
        JTextField locationField = new JTextField();
        inputPanel.add(new JLabel("Location Name:"));
        inputPanel.add(locationField);
        inputPanel.add(campersAtLocationBtn);

        JButton photographersAtDifficultyBtn = new JButton("Photographers at trail difficulty level");
        JTextField difficultyField = new JTextField();
        inputPanel.add(new JLabel("Difficulty Level (int):"));
        inputPanel.add(difficultyField);
        inputPanel.add(photographersAtDifficultyBtn);

        joinDialog.add(inputPanel, BorderLayout.CENTER);

        campersAtLocationBtn.addActionListener(e -> {
            String location = locationField.getText().trim();
            if (!location.isEmpty()) {
                List<String[]> results = joinOps.getCampersWhoReviewedTrailsAtLocation(location);
                displayResults("Campers at Location: " + location, results);
            } else {
                JOptionPane.showMessageDialog(joinDialog, "Please enter a location name.");
            }
        });

        photographersAtDifficultyBtn.addActionListener(e -> {
            try {
                int difficulty = Integer.parseInt(difficultyField.getText().trim());
                List<String[]> results = joinOps.getPhotographersWithCamerasAtDifficultyLevel(difficulty);
                displayResults("Photographers at Difficulty Level: " + difficulty, results);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(joinDialog, "Please enter a valid integer for difficulty.");
            }
        });

        joinDialog.setLocationRelativeTo(this);
        joinDialog.setVisible(true);
    }

    private void displayResults(String title, List<String[]> rows) {
        if (rows.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No results found for: " + title);
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (String[] row : rows) {
            sb.append(String.join(" | ", row)).append("\n");
        }

        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(600, 300));

        JOptionPane.showMessageDialog(this, scrollPane, title, JOptionPane.INFORMATION_MESSAGE);
    }


    public void showTrailUpdateDialog(Connection conn) {
        JFrame frame = new JFrame("Update Trail");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(0, 2));

        // Primary key
        JTextField trailIDField = new JTextField();

        // Updatable fields
        JTextField nameField = new JTextField();
        JTextField lengthField = new JTextField();
        JTextField elevationField = new JTextField();
        JTextField difficultyField = new JTextField();

        // Add fields to the UI
        frame.add(new JLabel("TrailID (PK):"));
        frame.add(trailIDField);

        frame.add(new JLabel("Name:"));
        frame.add(nameField);

        frame.add(new JLabel("Length:"));
        frame.add(lengthField);

        frame.add(new JLabel("Elevation:"));
        frame.add(elevationField);

        frame.add(new JLabel("Difficulty:"));
        frame.add(difficultyField);

        JButton submit = new JButton("Update");
        frame.add(submit);

        submit.addActionListener(e -> {
            UpdateOps updateOps = new UpdateOps(dbOperations.getConnection());

            boolean updated;
            try {
                updated = updateOps.updateTrail(Integer.parseInt(trailIDField.getText()),
                        nameField.getText(),
                        lengthField.getText().isEmpty() ? null : Integer.parseInt(lengthField.getText()),
                        elevationField.getText().isEmpty() ? null : Integer.parseInt(elevationField.getText()),
                        difficultyField.getText().isEmpty() ? null : Integer.parseInt(difficultyField.getText()));
                if (updated) {
                JOptionPane.showMessageDialog(this, "Trail updated successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadTrails(trailTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update trail.");
            }
            } catch (SQLException e1) {}
            // System.out.println(dbOperations.getConnection() != null);
        });
        frame.setVisible(true);
    }

    public void showReviewUpdateDialog(Connection conn) {
        JFrame frame = new JFrame("Update Review");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(0, 2));

        // Primary key
        JTextField reviewIDField = new JTextField();

        // Updatable fields
        JTextField titleField = new JTextField();
        JTextField bodyField = new JTextField();
        JTextField camperIDField = new JTextField();
        JTextField timestampField = new JTextField();
        JTextField trailIDField = new JTextField();
        JTextField scoreField = new JTextField();



        JButton submit = new JButton("Update");
        frame.add(new JLabel("ReviewID (PK):"));
        frame.add(reviewIDField);

        frame.add(new JLabel("Title:"));
        frame.add(titleField);

        frame.add(new JLabel("Body:"));
        frame.add(bodyField);

        frame.add(new JLabel("CamperID:"));
        frame.add(camperIDField);

        frame.add(new JLabel("Timestamp (yyyy-mm-dd hh:mm:ss):"));
        frame.add(timestampField);

        frame.add(new JLabel("TrailID:"));
        frame.add(trailIDField);

        frame.add(new JLabel("Score:"));
        frame.add(scoreField);
        frame.add(submit);

        submit.addActionListener(e -> {
            UpdateOps updateOps = new UpdateOps(dbOperations.getConnection());
            boolean updated;
            try {
                updated = updateOps.updateReview(
                    reviewIDField.getText().isEmpty() ? null : Integer.parseInt(reviewIDField.getText()),
                    titleField.getText().isEmpty() ? null : titleField.getText(),
                    bodyField.getText().isEmpty() ? null : bodyField.getText(),
                    camperIDField.getText().isEmpty() ? null : Integer.valueOf(camperIDField.getText()),
                    timestampField.getText().isEmpty() ? null : Timestamp.valueOf(timestampField.getText()),
                    trailIDField.getText().isEmpty() ? null : Integer.valueOf(trailIDField.getText()),
                    scoreField.getText().isEmpty() ? null : Integer.valueOf(scoreField.getText()));
                if (updated) {
                    JOptionPane.showMessageDialog(this, "Review updated successfully.");
                    LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                    loadOps.loadReview(reviewTableModel);
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to update review.");
                }
            } catch (SQLException e1) {}
            // System.out.println(dbOperations.getConnection() != null);
        });
        frame.setVisible(true);

    }

    private void openSelectionDialog() {
        JDialog dialog = new JDialog(this, "Selection Panel", true);
        dialog.setSize(800, 600);
        dialog.setLayout(new BorderLayout());
    
        SelectionOps selectionOps = new SelectionOps(dbOperations.getConnection());
    
        // Create tabbed pane for different entity types
        JTabbedPane selectionTabs = new JTabbedPane();
        
        // Trail Selection Tab
        JPanel trailPanel = createTrailSelectionPanel(selectionOps);
        selectionTabs.addTab("Trail Selection", trailPanel);
        
        // Camper Selection Tab
        JPanel camperPanel = createCamperSelectionPanel(selectionOps);
        selectionTabs.addTab("Camper Selection", camperPanel);
        
        // Photo Selection Tab
        JPanel photoPanel = createPhotoSelectionPanel(selectionOps);
        selectionTabs.addTab("Photo Selection", photoPanel);
        
        dialog.add(selectionTabs, BorderLayout.CENTER);
        
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private JPanel createTrailSelectionPanel(SelectionOps selectionOps) {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Filter input panel
        JPanel filterPanel = new JPanel(new GridBagLayout());
        filterPanel.setBorder(new TitledBorder("Trail Filters"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Filter fields
        JTextField difficultyField = new JTextField(10);
        JTextField minLengthField = new JTextField(10);
        JTextField maxLengthField = new JTextField(10);
        JTextField minElevationField = new JTextField(10);
        JTextField maxElevationField = new JTextField(10);
        
        // Logic selection
        JRadioButton andButton = new JRadioButton("AND", true);
        JRadioButton orButton = new JRadioButton("OR");
        ButtonGroup logicGroup = new ButtonGroup();
        logicGroup.add(andButton);
        logicGroup.add(orButton);
        
        // Layout filter fields
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        filterPanel.add(new JLabel("Difficulty:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(difficultyField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        filterPanel.add(new JLabel("Min Length:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(minLengthField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        filterPanel.add(new JLabel("Max Length:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(maxLengthField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        filterPanel.add(new JLabel("Min Elevation:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(minElevationField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        filterPanel.add(new JLabel("Max Elevation:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(maxElevationField, gbc);
        
        // Logic selection panel
        JPanel logicPanel = new JPanel(new FlowLayout());
        logicPanel.add(new JLabel("Logic:"));
        logicPanel.add(andButton);
        logicPanel.add(orButton);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        filterPanel.add(logicPanel, gbc);
        
        // Search button
        JButton searchButton = new JButton("Search Trails");
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        filterPanel.add(searchButton, gbc);
        
        panel.add(filterPanel, BorderLayout.NORTH);
        
        // Result table
        JTable resultTable = new JTable(new DefaultTableModel());
        JScrollPane resultScroll = new JScrollPane(resultTable);
        resultScroll.setBorder(new TitledBorder("Search Results"));
        panel.add(resultScroll, BorderLayout.CENTER);
        
        // Search button action
        searchButton.addActionListener(e -> {
            try {
                Integer difficulty = difficultyField.getText().trim().isEmpty() ? null : Integer.parseInt(difficultyField.getText());
                Integer minLength = minLengthField.getText().trim().isEmpty() ? null : Integer.parseInt(minLengthField.getText());
                Integer maxLength = maxLengthField.getText().trim().isEmpty() ? null : Integer.parseInt(maxLengthField.getText());
                Integer minElevation = minElevationField.getText().trim().isEmpty() ? null : Integer.parseInt(minElevationField.getText());
                Integer maxElevation = maxElevationField.getText().trim().isEmpty() ? null : Integer.parseInt(maxElevationField.getText());
                boolean useAndLogic = andButton.isSelected();
                
                List<String[]> data = selectionOps.selectTrailsWithConditions(
                    difficulty, minLength, maxLength, minElevation, maxElevation, useAndLogic);
                
                String[] headers = {"Trail ID", "Name", "Length", "Elevation", "Difficulty"};
                DefaultTableModel model = new DefaultTableModel(headers, 0);
                for (String[] row : data) {
                    model.addRow(row);
                }
                resultTable.setModel(model);
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Please enter valid numbers for numeric fields.");
            }
        });
        
        return panel;
    }
    
    private JPanel createCamperSelectionPanel(SelectionOps selectionOps) {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Filter input panel
        JPanel filterPanel = new JPanel(new GridBagLayout());
        filterPanel.setBorder(new TitledBorder("Camper Filters"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Filter fields
        JTextField tentTypeField = new JTextField(15);
        JTextField minDistanceField = new JTextField(10);
        JTextField maxDistanceField = new JTextField(10);
        JTextField minTrailsHikedField = new JTextField(10);
        
        // Logic selection
        JRadioButton andButton = new JRadioButton("AND", true);
        JRadioButton orButton = new JRadioButton("OR");
        ButtonGroup logicGroup = new ButtonGroup();
        logicGroup.add(andButton);
        logicGroup.add(orButton);
        
        // Layout filter fields
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        filterPanel.add(new JLabel("Tent Type:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(tentTypeField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        filterPanel.add(new JLabel("Min Distance Hiked:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(minDistanceField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        filterPanel.add(new JLabel("Max Distance Hiked:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(maxDistanceField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        filterPanel.add(new JLabel("Min Trails Hiked:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(minTrailsHikedField, gbc);
        
        // Logic selection panel
        JPanel logicPanel = new JPanel(new FlowLayout());
        logicPanel.add(new JLabel("Logic:"));
        logicPanel.add(andButton);
        logicPanel.add(orButton);
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        filterPanel.add(logicPanel, gbc);
        
        // Search button
        JButton searchButton = new JButton("Search Campers");
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        filterPanel.add(searchButton, gbc);
        
        panel.add(filterPanel, BorderLayout.NORTH);
        
        // Result table
        JTable resultTable = new JTable(new DefaultTableModel());
        JScrollPane resultScroll = new JScrollPane(resultTable);
        resultScroll.setBorder(new TitledBorder("Search Results"));
        panel.add(resultScroll, BorderLayout.CENTER);
        
        // Search button action
        searchButton.addActionListener(e -> {
            try {
                String tentType = tentTypeField.getText().trim().isEmpty() ? null : tentTypeField.getText();
                Float minDistance = minDistanceField.getText().trim().isEmpty() ? null : Float.parseFloat(minDistanceField.getText());
                Float maxDistance = maxDistanceField.getText().trim().isEmpty() ? null : Float.parseFloat(maxDistanceField.getText());
                Integer minTrailsHiked = minTrailsHikedField.getText().trim().isEmpty() ? null : Integer.parseInt(minTrailsHikedField.getText());
                boolean useAndLogic = andButton.isSelected();
                
                List<String[]> data = selectionOps.selectCampersWithConditions(
                    tentType, minDistance, maxDistance, minTrailsHiked, useAndLogic);
                
                String[] headers = {"Camper ID", "Name", "Tent Type", "Trails Hiked", "Distance Hiked", "Phone Number"};
                DefaultTableModel model = new DefaultTableModel(headers, 0);
                for (String[] row : data) {
                    model.addRow(row);
                }
                resultTable.setModel(model);
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Please enter valid numbers for numeric fields.");
            }
        });
        
        return panel;
    }
    
    private JPanel createPhotoSelectionPanel(SelectionOps selectionOps) {
        JPanel panel = new JPanel(new BorderLayout());
        
        // Filter input panel
        JPanel filterPanel = new JPanel(new GridBagLayout());
        filterPanel.setBorder(new TitledBorder("Photo Filters"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        // Filter fields
        JTextField minIsoField = new JTextField(10);
        JTextField maxIsoField = new JTextField(10);
        JTextField minResXField = new JTextField(10);
        JTextField maxResXField = new JTextField(10);
        JTextField minFValueField = new JTextField(10);
        JTextField maxFValueField = new JTextField(10);
        
        // Logic selection
        JRadioButton andButton = new JRadioButton("AND", true);
        JRadioButton orButton = new JRadioButton("OR");
        ButtonGroup logicGroup = new ButtonGroup();
        logicGroup.add(andButton);
        logicGroup.add(orButton);
        
        // Layout filter fields
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        filterPanel.add(new JLabel("Min ISO:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(minIsoField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        filterPanel.add(new JLabel("Max ISO:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(maxIsoField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        filterPanel.add(new JLabel("Min Resolution X:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(minResXField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        filterPanel.add(new JLabel("Max Resolution X:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(maxResXField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        filterPanel.add(new JLabel("Min F-Value:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(minFValueField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        filterPanel.add(new JLabel("Max F-Value:"), gbc);
        gbc.gridx = 1;
        filterPanel.add(maxFValueField, gbc);
        
        // Logic selection panel
        JPanel logicPanel = new JPanel(new FlowLayout());
        logicPanel.add(new JLabel("Logic:"));
        logicPanel.add(andButton);
        logicPanel.add(orButton);
        
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        filterPanel.add(logicPanel, gbc);
        
        // Search button
        JButton searchButton = new JButton("Search Photos");
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        filterPanel.add(searchButton, gbc);
        
        panel.add(filterPanel, BorderLayout.NORTH);
        
        // Result table
        JTable resultTable = new JTable(new DefaultTableModel());
        JScrollPane resultScroll = new JScrollPane(resultTable);
        resultScroll.setBorder(new TitledBorder("Search Results"));
        panel.add(resultScroll, BorderLayout.CENTER);
        
        // Search button action
        searchButton.addActionListener(e -> {
            try {
                Integer minIso = minIsoField.getText().trim().isEmpty() ? null : Integer.parseInt(minIsoField.getText());
                Integer maxIso = maxIsoField.getText().trim().isEmpty() ? null : Integer.parseInt(maxIsoField.getText());
                Integer minResX = minResXField.getText().trim().isEmpty() ? null : Integer.parseInt(minResXField.getText());
                Integer maxResX = maxResXField.getText().trim().isEmpty() ? null : Integer.parseInt(maxResXField.getText());
                Float minFValue = minFValueField.getText().trim().isEmpty() ? null : Float.parseFloat(minFValueField.getText());
                Float maxFValue = maxFValueField.getText().trim().isEmpty() ? null : Float.parseFloat(maxFValueField.getText());
                boolean useAndLogic = andButton.isSelected();
                
                List<String[]> data = selectionOps.selectPhotosWithConditions(
                    minIso, maxIso, minResX, maxResX, minFValue, maxFValue, useAndLogic);
                
                String[] headers = {"Photo ID", "Latitude", "Longitude", "ResX", "ResY", "ISO", "F-Value", "Upload Date"};
                DefaultTableModel model = new DefaultTableModel(headers, 0);
                for (String[] row : data) {
                    model.addRow(row);
                }
                resultTable.setModel(model);
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Please enter valid numbers for numeric fields.");
            }
        });
        
        return panel;
    } 

}