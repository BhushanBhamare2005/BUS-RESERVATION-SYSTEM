package com.busreservation.gui;

import com.busreservation.dao.BusDAO;
import com.busreservation.model.Bus;
import com.busreservation.model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class SearchBusFrame extends JFrame {
    private User user;
    private JComboBox<String> sourceCombo, destinationCombo;
    private JButton searchButton, backButton, bookButton;
    private JTable busTable;
    private DefaultTableModel tableModel;
    private List<Bus> searchResults;
    
    public SearchBusFrame(User user) {
        this.user = user;
        this.searchResults = new java.util.ArrayList<>();
        
        setTitle("Bus Reservation System - Search Buses");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 240, 240));
        
        // Search Panel
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.setBackground(new Color(220, 220, 220));
        searchPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        
        JLabel sourceLabel = new JLabel("From:");
        sourceLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        sourceCombo = new JComboBox<>();
        sourceCombo.setPreferredSize(new Dimension(150, 30));
        fillComboBox(sourceCombo, BusDAO.getAllSources());
        
        JLabel destLabel = new JLabel("To:");
        destLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        destinationCombo = new JComboBox<>();
        destinationCombo.setPreferredSize(new Dimension(150, 30));
        fillComboBox(destinationCombo, BusDAO.getAllDestinations());
        
        searchButton = new JButton("Search");
        searchButton.setFont(new Font("Arial", Font.BOLD, 12));
        searchButton.setBackground(new Color(0, 153, 0));
        searchButton.setForeground(Color.WHITE);
        searchButton.setPreferredSize(new Dimension(100, 30));
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSearch();
            }
        });
        
        searchPanel.add(sourceLabel);
        searchPanel.add(sourceCombo);
        searchPanel.add(destLabel);
        searchPanel.add(destinationCombo);
        searchPanel.add(searchButton);
        
        mainPanel.add(searchPanel, BorderLayout.NORTH);
        
        // Table Panel
        JPanel tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());
        
        String[] columns = {"Bus ID", "Bus Name", "Bus Number", "Source", "Destination", "Departure", "Seats Available", "Fare"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        busTable = new JTable(tableModel);
        busTable.setFont(new Font("Arial", Font.PLAIN, 11));
        busTable.setRowHeight(25);
        busTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        busTable.getTableHeader().setBackground(new Color(0, 102, 204));
        busTable.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(busTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        
        // Button Panel
        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        btnPanel.setBackground(new Color(240, 240, 240));
        
        bookButton = new JButton("Book Selected");
        bookButton.setFont(new Font("Arial", Font.BOLD, 12));
        bookButton.setBackground(new Color(0, 153, 0));
        bookButton.setForeground(Color.WHITE);
        bookButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bookSelectedBus();
            }
        });
        
        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 12));
        backButton.setBackground(new Color(204, 0, 0));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new DashboardFrame(user);
                dispose();
            }
        });
        
        btnPanel.add(bookButton);
        btnPanel.add(backButton);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        setVisible(true);
    }
    
    private void fillComboBox(JComboBox<String> combo, List<String> items) {
        for (String item : items) {
            combo.addItem(item);
        }
    }
    
    private void performSearch() {
        String source = (String) sourceCombo.getSelectedItem();
        String destination = (String) destinationCombo.getSelectedItem();
        
        System.out.println("DEBUG: Search initiated - From: " + source + " To: " + destination);
        
        if (source == null || destination == null || source.equals(destination)) {
            System.out.println("DEBUG: Invalid selection or same source/destination");
            JOptionPane.showMessageDialog(this, "Please select different source and destination!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        System.out.println("DEBUG: Calling BusDAO.searchBuses()");
        searchResults = BusDAO.searchBuses(source, destination);
        
        System.out.println("DEBUG: Search returned " + searchResults.size() + " results");
        
        tableModel.setRowCount(0);
        if (searchResults.isEmpty()) {
            System.out.println("DEBUG: No buses found");
            JOptionPane.showMessageDialog(this, "No buses found for this route!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        for (Bus bus : searchResults) {
            Object[] row = {
                bus.getBusId(),
                bus.getBusName(),
                bus.getBusNumber(),
                bus.getSource(),
                bus.getDestination(),
                bus.getDepartureTime(),
                bus.getAvailableSeats(),
                "₹" + bus.getFare()
            };
            tableModel.addRow(row);
        }
        
        System.out.println("DEBUG: Table updated with " + searchResults.size() + " buses");
    }
    
    private void bookSelectedBus() {
        int selectedRow = busTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a bus!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Bus selectedBus = searchResults.get(selectedRow);
        new BookingFrame(user, selectedBus);
        dispose();
    }
}
