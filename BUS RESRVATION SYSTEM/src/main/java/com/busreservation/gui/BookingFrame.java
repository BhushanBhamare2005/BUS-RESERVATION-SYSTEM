package com.busreservation.gui;

import com.busreservation.dao.BusDAO;
import com.busreservation.dao.ReservationDAO;
import com.busreservation.model.Bus;
import com.busreservation.model.Reservation;
import com.busreservation.model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BookingFrame extends JFrame {
    private User user;
    private Bus bus;
    private JSpinner seatsSpinner;
    private JButton confirmButton, cancelButton;
    private JTextArea busDetailsArea;
    
    public BookingFrame(User user, Bus bus) {
        this.user = user;
        this.bus = bus;
        
        setTitle("Bus Reservation System - Book Bus");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 240, 240));
        
        // Header
        JLabel headerLabel = new JLabel("Booking Details");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerLabel.setForeground(new Color(0, 102, 204));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.add(headerLabel, BorderLayout.NORTH);
        
        // Details Panel
        JPanel detailsPanel = new JPanel();
        detailsPanel.setLayout(new BorderLayout());
        detailsPanel.setBackground(new Color(240, 240, 240));
        detailsPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        busDetailsArea = new JTextArea();
        busDetailsArea.setEditable(false);
        busDetailsArea.setFont(new Font("Arial", Font.PLAIN, 13));
        busDetailsArea.setBackground(new Color(255, 255, 255));
        busDetailsArea.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        
        String details = "Bus Name: " + bus.getBusName() + "\n" +
                        "Bus Number: " + bus.getBusNumber() + "\n" +
                        "Route: " + bus.getSource() + " → " + bus.getDestination() + "\n" +
                        "Departure: " + bus.getDepartureTime() + "\n" +
                        "Arrival: " + bus.getArrivalTime() + "\n" +
                        "Fare per Seat: ₹" + bus.getFare() + "\n" +
                        "Available Seats: " + bus.getAvailableSeats() + "\n" +
                        "Bus Type: " + bus.getBusType();
        
        busDetailsArea.setText(details);
        
        detailsPanel.add(busDetailsArea, BorderLayout.CENTER);
        mainPanel.add(detailsPanel, BorderLayout.CENTER);
        
        // Booking Panel
        JPanel bookingPanel = new JPanel();
        bookingPanel.setLayout(new GridBagLayout());
        bookingPanel.setBackground(new Color(240, 240, 240));
        bookingPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        JLabel seatsLabel = new JLabel("Number of Seats:");
        seatsLabel.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridx = 0;
        gbc.gridy = 0;
        bookingPanel.add(seatsLabel, gbc);
        
        seatsSpinner = new JSpinner(new SpinnerNumberModel(1, 1, bus.getAvailableSeats(), 1));
        seatsSpinner.setPreferredSize(new Dimension(100, 30));
        gbc.gridx = 1;
        bookingPanel.add(seatsSpinner, gbc);
        
        JLabel totalLabel = new JLabel("Total Fare: ₹");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 13));
        totalLabel.setForeground(new Color(0, 153, 0));
        gbc.gridx = 0;
        gbc.gridy = 1;
        bookingPanel.add(totalLabel, gbc);
        
        JLabel totalPriceLabel = new JLabel(String.format("%.2f", bus.getFare()));
        totalPriceLabel.setFont(new Font("Arial", Font.BOLD, 13));
        totalPriceLabel.setForeground(new Color(0, 153, 0));
        gbc.gridx = 1;
        bookingPanel.add(totalPriceLabel, gbc);
        
        seatsSpinner.addChangeListener(e -> {
            int seats = (int) seatsSpinner.getValue();
            double total = seats * bus.getFare();
            totalPriceLabel.setText(String.format("%.2f", total));
        });
        
        mainPanel.add(bookingPanel, BorderLayout.SOUTH);
        
        // Button Panel
        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        btnPanel.setBackground(new Color(240, 240, 240));
        
        confirmButton = new JButton("Select Seats");
        confirmButton.setFont(new Font("Arial", Font.BOLD, 13));
        confirmButton.setBackground(new Color(0, 153, 0));
        confirmButton.setForeground(Color.WHITE);
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmBooking();
            }
        });
        
        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Arial", Font.BOLD, 13));
        cancelButton.setBackground(new Color(204, 0, 0));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new SearchBusFrame(user);
                dispose();
            }
        });
        
        btnPanel.add(confirmButton);
        btnPanel.add(cancelButton);
        
        // Override content pane to add button panel at bottom
        JPanel contentPane = new JPanel();
        contentPane.setLayout(new BorderLayout());
        contentPane.add(mainPanel, BorderLayout.CENTER);
        contentPane.add(btnPanel, BorderLayout.SOUTH);
        
        setContentPane(contentPane);
        setVisible(true);
    }
    
    private void confirmBooking() {
        int seats = (int) seatsSpinner.getValue();
        
        if (seats > bus.getAvailableSeats()) {
            JOptionPane.showMessageDialog(this, "Not enough seats available!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Go to seat selection frame
        new SeatSelectionFrame(user, bus, seats);
        dispose();
    }
}
