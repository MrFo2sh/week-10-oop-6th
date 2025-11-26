import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class Program extends JFrame {
    private ArrayList<Vehicle> vehicleList;
    private DefaultTableModel tableModel;
    private JTable vehicleTable;
    private JTextArea outputArea;
    private JButton startButton;
    private JButton startAllButton;
    private JButton viewInfoButton;
    private JButton addButton;

    public Program() {
        // Initialize the vehicle list
        vehicleList = new ArrayList<Vehicle>();
        vehicleList.add(new Vehicle("Banana Boat", 2019));
        vehicleList.add(new Car("Toyota", 2020));
        vehicleList.add(new Motorcycle("Yamaha", 2022));
        vehicleList.add(new Bicycle("Trinx", 2024));

        // Set up the frame
        setTitle("Vehicle Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Create the table
        String[] columnNames = {"Type", "Name", "Year"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        vehicleTable = new JTable(tableModel);
        vehicleTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        vehicleTable.getTableHeader().setReorderingAllowed(false);
        JScrollPane tableScrollPane = new JScrollPane(vehicleTable);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder("Vehicle List"));

        // Populate the table
        updateTable();

        // Create output area
        outputArea = new JTextArea(8, 50);
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane outputScrollPane = new JScrollPane(outputArea);
        outputScrollPane.setBorder(BorderFactory.createTitledBorder("Output"));

        // Create button panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        
        startButton = new JButton("Start Selected Vehicle");
        startAllButton = new JButton("Start All Vehicles");
        viewInfoButton = new JButton("View Vehicle Info");
        addButton = new JButton("Add Vehicle");

        // Add action listeners
        startButton.addActionListener(e -> startSelectedVehicle());
        startAllButton.addActionListener(e -> startAllVehicles());
        viewInfoButton.addActionListener(e -> viewVehicleInfo());
        addButton.addActionListener(e -> addVehicle());

        buttonPanel.add(startButton);
        buttonPanel.add(startAllButton);
        buttonPanel.add(viewInfoButton);
        buttonPanel.add(addButton);

        // Add components to frame
        add(tableScrollPane, BorderLayout.CENTER);
        add(outputScrollPane, BorderLayout.SOUTH);
        add(buttonPanel, BorderLayout.NORTH);

        setVisible(true);
    }

    private void updateTable() {
        tableModel.setRowCount(0);
        for (Vehicle v : vehicleList) {
            String type = v.getClass().getSimpleName();
            tableModel.addRow(new Object[]{type, v.getName(), v.getYear()});
        }
    }

    private void startSelectedVehicle() {
        int selectedRow = vehicleTable.getSelectedRow();
        if (selectedRow >= 0) {
            Vehicle vehicle = vehicleList.get(selectedRow);
            outputArea.append(">>> Starting selected vehicle:\n");
            
            // Capture the output by temporarily redirecting System.out
            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            java.io.PrintStream ps = new java.io.PrintStream(baos);
            java.io.PrintStream old = System.out;
            System.setOut(ps);
            
            vehicle.start();
            
            System.out.flush();
            System.setOut(old);
            outputArea.append(baos.toString());
            outputArea.append("\n");
        } else {
            JOptionPane.showMessageDialog(this, 
                "Please select a vehicle from the table.", 
                "No Selection", 
                JOptionPane.WARNING_MESSAGE);
        }
    }

    private void startAllVehicles() {
        outputArea.append(">>> Starting all vehicles:\n");
        
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        java.io.PrintStream ps = new java.io.PrintStream(baos);
        java.io.PrintStream old = System.out;
        System.setOut(ps);
        
        for (Vehicle v : vehicleList) {
            v.start();
        }
        
        System.out.flush();
        System.setOut(old);
        outputArea.append(baos.toString());
        outputArea.append("\n");
    }

    private void viewVehicleInfo() {
        int selectedRow = vehicleTable.getSelectedRow();
        if (selectedRow >= 0) {
            Vehicle vehicle = vehicleList.get(selectedRow);
            outputArea.append(">>> Vehicle Information:\n");
            
            java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
            java.io.PrintStream ps = new java.io.PrintStream(baos);
            java.io.PrintStream old = System.out;
            System.setOut(ps);
            
            Vehicle.printVehicleInfo(vehicle);
            
            System.out.flush();
            System.setOut(old);
            outputArea.append(baos.toString());
            outputArea.append("\n");
        } else {
            JOptionPane.showMessageDialog(this, 
                "Please select a vehicle from the table.", 
                "No Selection", 
                JOptionPane.WARNING_MESSAGE);
        }
    }

    private void addVehicle() {
        String[] types = {"Vehicle", "Car", "Motorcycle", "Bicycle"};
        String type = (String) JOptionPane.showInputDialog(this,
                "Select vehicle type:",
                "Add Vehicle",
                JOptionPane.QUESTION_MESSAGE,
                null,
                types,
                types[0]);

        if (type != null) {
            String name = JOptionPane.showInputDialog(this, "Enter vehicle name:");
            if (name != null && !name.trim().isEmpty()) {
                String yearStr = JOptionPane.showInputDialog(this, "Enter vehicle year:");
                try {
                    int year = Integer.parseInt(yearStr);
                    Vehicle newVehicle;
                    
                    switch (type) {
                        case "Car":
                            newVehicle = new Car(name, year);
                            break;
                        case "Motorcycle":
                            newVehicle = new Motorcycle(name, year);
                            break;
                        case "Bicycle":
                            newVehicle = new Bicycle(name, year);
                            break;
                        default:
                            newVehicle = new Vehicle(name, year);
                    }
                    
                    vehicleList.add(newVehicle);
                    updateTable();
                    outputArea.append(">>> Added new " + type + ": " + name + " (" + year + ")\n\n");
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this,
                            "Invalid year format. Please enter a valid number.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    public static void main(String[] args) {
        // Use SwingUtilities to ensure GUI is created on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> new Program());
    }
}
