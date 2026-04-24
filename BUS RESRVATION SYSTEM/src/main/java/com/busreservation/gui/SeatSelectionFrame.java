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
import java.util.ArrayList;
import java.util.List;

public class SeatSelectionFrame extends JFrame {
    private User user;
    private Bus bus;
    private int numberOfSeats;
    private List<Integer> selectedSeats;
    private List<JButton> seatButtons;
    private JLabel selectedLabel;
    private JButton nextButton, cancelButton;
    
    public SeatSelectionFrame(User user, Bus bus, int numberOfSeats) {
        this.user = user;
        this.bus = bus;
        this.numberOfSeats = numberOfSeats;
        this.selectedSeats = new ArrayList<>();
        this.seatButtons = new ArrayList<>();
        
        setTitle("Bus Reservation System - Select Seats");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 650);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 240, 240));
        
        // Header
        JLabel headerLabel = new JLabel("Select Your Seats");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerLabel.setForeground(new Color(0, 102, 204));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.add(headerLabel, BorderLayout.NORTH);
        
        // Info Panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        infoPanel.setBackground(new Color(220, 240, 255));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        JLabel infoLabel = new JLabel("Bus: " + bus.getBusName() + " | Route: " + bus.getSource() + " → " + 
                                      bus.getDestination() + " | Select " + numberOfSeats + " seat(s)");
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        infoPanel.add(infoLabel);
        mainPanel.add(infoPanel, BorderLayout.NORTH);
        
        // Seat Selection Panel
        JPanel seatPanel = new JPanel();
        seatPanel.setLayout(new GridBagLayout());
        seatPanel.setBackground(new Color(240, 240, 240));
        seatPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        
        int totalSeats = bus.getTotalSeats();
        int seatsPerRow = 6;
        
        // Calculate which seats are available based on booked seats
        // For now, we'll show all seats as available, but in a real system,
        // you'd query the database for booked seats
        for (int i = 1; i <= totalSeats; i++) {
            int row = (i - 1) / seatsPerRow;
            int col = (i - 1) % seatsPerRow;
            
            gbc.gridx = col;
            gbc.gridy = row;
            gbc.insets = new Insets(5, 5, 5, 5);
            
            JButton seatButton = createSeatButton(i);
            seatButtons.add(seatButton);
            seatPanel.add(seatButton, gbc);
        }
        
        JScrollPane scrollPane = new JScrollPane(seatPanel);
        scrollPane.setBackground(new Color(240, 240, 240));
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Legend Panel
        JPanel legendPanel = new JPanel();
        legendPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 20, 10));
        legendPanel.setBackground(new Color(220, 220, 220));
        legendPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        JButton availableDemo = new JButton();
        availableDemo.setPreferredSize(new Dimension(50, 30));
        availableDemo.setBackground(new Color(0, 153, 0));
        availableDemo.setEnabled(false);
        
        JButton selectedDemo = new JButton();
        selectedDemo.setPreferredSize(new Dimension(50, 30));
        selectedDemo.setBackground(new Color(0, 102, 204));
        selectedDemo.setEnabled(false);
        
        JButton bookedDemo = new JButton();
        bookedDemo.setPreferredSize(new Dimension(50, 30));
        bookedDemo.setBackground(Color.GRAY);
        bookedDemo.setEnabled(false);
        
        legendPanel.add(new JLabel("Available:"));
        legendPanel.add(availableDemo);
        legendPanel.add(new JLabel("Selected:"));
        legendPanel.add(selectedDemo);
        legendPanel.add(new JLabel("Booked:"));
        legendPanel.add(bookedDemo);
        
        mainPanel.add(legendPanel, BorderLayout.SOUTH);
        
        // Info and Button Panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout());
        bottomPanel.setBackground(new Color(240, 240, 240));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        selectedLabel = new JLabel("Selected Seats: ");
        selectedLabel.setFont(new Font("Arial", Font.BOLD, 13));
        selectedLabel.setForeground(new Color(0, 102, 204));
        bottomPanel.add(selectedLabel, BorderLayout.WEST);
        
        // Button Panel
        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        btnPanel.setBackground(new Color(240, 240, 240));
        
        nextButton = new JButton("Confirm Booking");
        nextButton.setFont(new Font("Arial", Font.BOLD, 12));
        nextButton.setBackground(new Color(0, 153, 0));
        nextButton.setForeground(Color.WHITE);
        nextButton.setPreferredSize(new Dimension(180, 35));
        nextButton.setEnabled(false);
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                completeBooking();
            }
        });
        
        cancelButton = new JButton("Cancel");
        cancelButton.setFont(new Font("Arial", Font.BOLD, 12));
        cancelButton.setBackground(new Color(204, 0, 0));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setPreferredSize(new Dimension(100, 35));
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new SearchBusFrame(user);
                dispose();
            }
        });
        
        btnPanel.add(nextButton);
        btnPanel.add(cancelButton);
        bottomPanel.add(btnPanel, BorderLayout.EAST);
        
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        setContentPane(mainPanel);
        setVisible(true);
    }
    
    private JButton createSeatButton(int seatNumber) {
        JButton button = new JButton(String.valueOf(seatNumber));
        button.setPreferredSize(new Dimension(50, 50));
        button.setFont(new Font("Arial", Font.BOLD, 11));
        button.setBackground(new Color(0, 153, 0));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                toggleSeatSelection(button, seatNumber);
            }
        });
        
        return button;
    }
    
    private void toggleSeatSelection(JButton button, int seatNumber) {
        if (selectedSeats.contains(seatNumber)) {
            // Deselect seat
            selectedSeats.remove(Integer.valueOf(seatNumber));
            button.setBackground(new Color(0, 153, 0));
        } else {
            // Select seat if limit not reached
            if (selectedSeats.size() < numberOfSeats) {
                selectedSeats.add(seatNumber);
                button.setBackground(new Color(0, 102, 204));
            } else {
                JOptionPane.showMessageDialog(this, 
                    "You can only select " + numberOfSeats + " seat(s)!", 
                    "Selection Limit", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        
        // Update UI
        updateSelectedLabel();
        nextButton.setEnabled(selectedSeats.size() == numberOfSeats);
    }
    
    private void updateSelectedLabel() {
        StringBuilder seatList = new StringBuilder("Selected Seats: ");
        for (int i = 0; i < selectedSeats.size(); i++) {
            if (i > 0) seatList.append(", ");
            seatList.append(selectedSeats.get(i));
        }
        selectedLabel.setText(seatList.toString());
    }
    
    private void completeBooking() {
        // Create seat string
        StringBuilder seatString = new StringBuilder();
        for (int i = 0; i < selectedSeats.size(); i++) {
            if (i > 0) seatString.append(", ");
            seatString.append("Seat-").append(selectedSeats.get(i));
        }
        
        double totalFare = numberOfSeats * bus.getFare();
        
        // Create reservation directly (no payment required)
        Reservation reservation = new Reservation(user.getUserId(), bus.getBusId(), 
                                                 numberOfSeats, totalFare, seatString.toString());
        
        // Show processing dialog
        JDialog processingDialog = new JDialog(this, "Processing Booking", true);
        processingDialog.setSize(300, 150);
        processingDialog.setLocationRelativeTo(this);
        processingDialog.setResizable(false);
        
        JPanel dialogPanel = new JPanel();
        dialogPanel.setLayout(new BoxLayout(dialogPanel, BoxLayout.Y_AXIS));
        dialogPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel processingLabel = new JLabel("Confirming your booking...");
        processingLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        processingLabel.setAlignmentX(javax.swing.JComponent.CENTER_ALIGNMENT);
        
        JProgressBar progressBar = new JProgressBar();
        progressBar.setIndeterminate(true);
        progressBar.setAlignmentX(javax.swing.JComponent.CENTER_ALIGNMENT);
        
        dialogPanel.add(processingLabel);
        dialogPanel.add(Box.createVerticalStrut(10));
        dialogPanel.add(progressBar);
        
        processingDialog.add(dialogPanel);
        
        // Process booking in background thread
        new Thread(() -> {
            try {
                Thread.sleep(1500); // Simulate processing
                
                // Save to database
                boolean bookingSuccess = false;
                
                if (BusDAO.updateAvailableSeats(bus.getBusId(), numberOfSeats)) {
                    bookingSuccess = ReservationDAO.bookBus(reservation);
                }
                
                processingDialog.dispose();
                
                if (bookingSuccess) {
                    JOptionPane.showMessageDialog(SeatSelectionFrame.this,
                        "Booking Confirmed!\n\n" +
                        "Seats: " + seatString.toString() + "\n" +
                        "Total Fare: ₹" + String.format("%.2f", totalFare),
                        "Booking Successful", JOptionPane.INFORMATION_MESSAGE);
                    
                    new DashboardFrame(user);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(SeatSelectionFrame.this,
                        "Booking failed. Please try again or contact support.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (InterruptedException e) {
                processingDialog.dispose();
                JOptionPane.showMessageDialog(SeatSelectionFrame.this,
                    "Booking processing interrupted: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        }).start();
        
        processingDialog.setVisible(true);
    }
}
