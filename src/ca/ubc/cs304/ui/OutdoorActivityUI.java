package ca.ubc.cs304.ui;

import ca.ubc.cs304.database.CreateOps;
import ca.ubc.cs304.database.DatabaseConnectionHandler;
import ca.ubc.cs304.database.InsertOps;
import ca.ubc.cs304.database.LoadOps;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import ca.ubc.cs304.model.*;

public class OutdoorActivityUI extends JFrame {
    private JTabbedPane tabbedPane;
    private DefaultTableModel trailTableModel;
    private DefaultTableModel photographerTableModel;
    private DefaultTableModel reviewTableModel;
    private DefaultTableModel photoTableModel;
    private DefaultTableModel weatherTableModel;
    private DefaultTableModel camperTableModel;
    private DatabaseConnectionHandler dbOperations;
    
    public OutdoorActivityUI(DatabaseConnectionHandler dbHandler) {
        initializeUI();
        this.dbOperations = dbHandler;
        
        CreateOps createOps = new CreateOps(dbOperations.getConnection());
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
        
        add(tabbedPane, BorderLayout.CENTER);
        
        createMenuBar();
        
        setSize(1400, 900);
        setLocationRelativeTo(null);
    }
    
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        JMenu fileMenu = new JMenu("File");
        JMenuItem connectDB = new JMenuItem("Connect to Database");
        JMenuItem disconnectDB = new JMenuItem("Disconnect");
        JMenuItem exitItem = new JMenuItem("Exit");
        
        fileMenu.add(connectDB);
        fileMenu.add(disconnectDB);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        
        JMenu queryMenu = new JMenu("Queries");
        JMenuItem complexQuery = new JMenuItem("Complex Queries");
        JMenuItem reports = new JMenuItem("Generate Reports");
        
        queryMenu.add(complexQuery);
        queryMenu.add(reports);
        
        menuBar.add(fileMenu);
        menuBar.add(queryMenu);
        
        setJMenuBar(menuBar);
        

        exitItem.addActionListener(e -> System.exit(0));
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
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Trail ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(trailIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Length (km)"), gbc);
        gbc.gridx = 1;
        formPanel.add(lengthField, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Elevation (m):"), gbc);
        gbc.gridx = 1;
        formPanel.add(elevationField, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Difficulty (0-5)"), gbc);
        gbc.gridx = 1;
        formPanel.add(difficultyField, gbc);
        gbc.gridx = 0; gbc.gridy = 5;
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Trail");
        JButton updateButton = new JButton("Update Trail");
        JButton deleteButton = new JButton("Delete Trail");
        JButton clearButton = new JButton("Clear");
        JButton viewDetailsButton = new JButton("View Length/Elevation Details");
        JButton loadTableButton = new JButton("Load Trails");
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(viewDetailsButton);
        buttonPanel.add(loadTableButton);
        
        gbc.gridx = 0; gbc.gridy = 6; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        String[] trailColumns = {"Trail ID", "Name", "Length", "Elevation", "Difficulty"};
        trailTableModel = new DefaultTableModel(trailColumns, 0);
        JTable trailTable = new JTable(trailTableModel);
        JScrollPane trailScrollPane = new JScrollPane(trailTable);
        trailScrollPane.setBorder(new TitledBorder("Trails List"));
        
        
        loadTableButton.addActionListener(e -> {
            LoadOps loadOps = new LoadOps(dbOperations.getConnection());
            loadOps.loadTrails(trailTableModel);
        });

        addButton.addActionListener(e -> {
            InsertOps insertOps = new InsertOps(dbOperations.getConnection());
            boolean inserted = insertOps.insertTrail(new Trail(
                    Integer.parseInt(trailIdField.getText()),
                    nameField.getText(),
                    Integer.parseInt(lengthField.getText()),
                    Integer.parseInt(elevationField.getText()),
                    Integer.parseInt(difficultyField.getText())
            ));
            if (inserted) {
                JOptionPane.showMessageDialog(this, "Trail added successfully.");
                LoadOps loadOps = new LoadOps(dbOperations.getConnection());
                loadOps.loadTrails(trailTableModel);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add trail.");
            }
            // System.out.println(dbOperations.getConnection() != null);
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
        JTextField phoneField = new JTextField(15);
        JTextField emailField = new JTextField(25);
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Photographer ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(photographerIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        formPanel.add(phoneField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        formPanel.add(emailField, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Photographer");
        JButton updateButton = new JButton("Update Photographer");
        JButton deleteButton = new JButton("Delete Photographer");
        JButton clearButton = new JButton("Clear");
        JButton viewCamerasButton = new JButton("View Cameras");
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(viewCamerasButton);
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        

        String[] photographerColumns = {"ID", "Name", "Phone", "Email"};
        photographerTableModel = new DefaultTableModel(photographerColumns, 0);
        JTable photographerTable = new JTable(photographerTableModel);
        JScrollPane photographerScrollPane = new JScrollPane(photographerTable);
        photographerScrollPane.setBorder(new TitledBorder("Photographers List"));
  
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
        JTextField tentCapacityField = new JTextField(10);
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Camper ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(camperIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Tent Capacity:"), gbc);
        gbc.gridx = 1;
        formPanel.add(tentCapacityField, gbc);
        

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Camper");
        JButton updateButton = new JButton("Update Camper");
        JButton deleteButton = new JButton("Delete Camper");
        JButton clearButton = new JButton("Clear");
        JButton viewSleepingButton = new JButton("View Sleeping Locations");
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(viewSleepingButton);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        

        String[] camperColumns = {"Camper ID", "Tent Capacity"};
        camperTableModel = new DefaultTableModel(camperColumns, 0);
        JTable camperTable = new JTable(camperTableModel);
        JScrollPane camperScrollPane = new JScrollPane(camperTable);
        camperScrollPane.setBorder(new TitledBorder("Campers List"));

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
        bodyArea.setLineWrap(true);
        JSpinner scoreSpinner = new JSpinner(new SpinnerNumberModel(5, 1, 10, 1));
        JTextField trailIdField = new JTextField(10);
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Review ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(reviewIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Title:"), gbc);
        gbc.gridx = 1;
        formPanel.add(titleField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Review Body:"), gbc);
        gbc.gridx = 1; gbc.fill = GridBagConstraints.BOTH;
        formPanel.add(new JScrollPane(bodyArea), gbc);
        
        gbc.fill = GridBagConstraints.NONE;
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Score (1-10):"), gbc);
        gbc.gridx = 1;
        formPanel.add(scoreSpinner, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Trail ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(trailIdField, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Review");
        JButton updateButton = new JButton("Update Review");
        JButton deleteButton = new JButton("Delete Review");
        JButton clearButton = new JButton("Clear");
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        String[] reviewColumns = {"Review ID", "Title", "Score", "Trail ID", "Date"};
        reviewTableModel = new DefaultTableModel(reviewColumns, 0);
        JTable reviewTable = new JTable(reviewTableModel);
        JScrollPane reviewScrollPane = new JScrollPane(reviewTable);
        reviewScrollPane.setBorder(new TitledBorder("Reviews List"));
        
       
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
        JTextField locationIdField = new JTextField(10);
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Photo ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(photoIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Upload Date:"), gbc);
        gbc.gridx = 1;
        formPanel.add(uploadDateField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("F-Value:"), gbc);
        gbc.gridx = 1;
        formPanel.add(fValueField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Resolution X:"), gbc);
        gbc.gridx = 1;
        formPanel.add(resXField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Resolution Y:"), gbc);
        gbc.gridx = 1;
        formPanel.add(resYField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("ISO:"), gbc);
        gbc.gridx = 1;
        formPanel.add(isoField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6;
        formPanel.add(new JLabel("Location ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(locationIdField, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Photo");
        JButton viewButton = new JButton("View Photo");
        JButton deleteButton = new JButton("Delete Photo");
        JButton clearButton = new JButton("Clear");
        
        buttonPanel.add(addButton);
        buttonPanel.add(viewButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        
        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        String[] photoColumns = {"Photo ID", "Upload Date", "F-Value", "ResX", "ResY", "ISO", "Location"};
        photoTableModel = new DefaultTableModel(photoColumns, 0);
        JTable photoTable = new JTable(photoTableModel);
        JScrollPane photoScrollPane = new JScrollPane(photoTable);
        photoScrollPane.setBorder(new TitledBorder("Photos List"));
        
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
        JTextField timeField = new JTextField(15);
        JTextField locationIdField = new JTextField(10);
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Weather ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(weatherIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Time:"), gbc);
        gbc.gridx = 1;
        formPanel.add(timeField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Location ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(locationIdField, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Weather Data");
        JButton viewTempHumidityButton = new JButton("View Temp/Humidity Details");
        JButton clearButton = new JButton("Clear");
        
        buttonPanel.add(addButton);
        buttonPanel.add(viewTempHumidityButton);
        buttonPanel.add(clearButton);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        String[] weatherColumns = {"Weather ID", "Time", "Location ID"};
        weatherTableModel = new DefaultTableModel(weatherColumns, 0);
        JTable weatherTable = new JTable(weatherTableModel);
        JScrollPane weatherScrollPane = new JScrollPane(weatherTable);
        weatherScrollPane.setBorder(new TitledBorder("Weather Data"));
                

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
        
        JTextField locationIdField = new JTextField(10);
        JTextField nameField = new JTextField(20);
        JTextField latitudeField = new JTextField(15);
        JTextField longitudeField = new JTextField(15);
        
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        formPanel.add(new JLabel("Location ID:"), gbc);
        gbc.gridx = 1;
        formPanel.add(locationIdField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Latitude:"), gbc);
        gbc.gridx = 1;
        formPanel.add(latitudeField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Longitude:"), gbc);
        gbc.gridx = 1;
        formPanel.add(longitudeField, gbc);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addButton = new JButton("Add Location");
        JButton updateButton = new JButton("Update Location");
        JButton deleteButton = new JButton("Delete Location");
        JButton clearButton = new JButton("Clear");
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);
        
        String[] locationColumns = {"Location ID", "Name", "Latitude", "Longitude"};
        DefaultTableModel locationTableModel = new DefaultTableModel(locationColumns, 0);
        JTable locationTable = new JTable(locationTableModel);
        JScrollPane locationScrollPane = new JScrollPane(locationTable);
        locationScrollPane.setBorder(new TitledBorder("Locations List"));
        
        panel.add(formPanel, BorderLayout.NORTH);
        panel.add(locationScrollPane, BorderLayout.CENTER);
        
        return panel;
    }
    

    public void handleInsertTrail() {
    }
}