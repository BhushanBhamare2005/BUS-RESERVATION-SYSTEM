package com.busreservation.gui;

import com.busreservation.dao.ReservationDAO;
import com.busreservation.model.Reservation;
import com.busreservation.model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MyBookingsFrame extends JFrame {
    private User user;
    private JTable bookingsTable;
    private DefaultTableModel tableModel;
    private JButton cancelButton, backButton;
    
    public MyBookingsFrame(User user) {
        this.user = user;
        
        setTitle("Bus Reservation System - My Bookings");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 240, 240));
        
        // Header
        JLabel headerLabel = new JLabel("Your Reservations");
        headerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        headerLabel.setForeground(new Color(0, 102, 204));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.add(headerLabel, BorderLayout.NORTH);
        
        // Table Panel
        JPanel tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());
        tablePanel.setBackground(new Color(240, 240, 240));
        tablePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        String[] columns = {"Reservation ID", "Bus ID", "Seats", "Fare", "Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        bookingsTable = new JTable(tableModel);
        bookingsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        bookingsTable.setRowHeight(25);
        bookingsTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        bookingsTable.getTableHeader().setBackground(new Color(0, 102, 204));
        bookingsTable.getTableHeader().setForeground(Color.WHITE);
        
        JScrollPane scrollPane = new JScrollPane(bookingsTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        
        mainPanel.add(tablePanel, BorderLayout.CENTER);
        
        // Button Panel
        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        btnPanel.setBackground(new Color(240, 240, 240));
        
        cancelButton = new JButton("Cancel Selected");
        cancelButton.setFont(new Font("Arial", Font.BOLD, 12));
        cancelButton.setBackground(new Color(204, 0, 0));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cancelSelectedBooking();
            }
        });
        
        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 12));
        backButton.setBackground(new Color(102, 102, 102));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new DashboardFrame(user);
                dispose();
            }
        });
        
        btnPanel.add(cancelButton);
        btnPanel.add(backButton);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        loadBookings();
        setVisible(true);
    }
    
    private void loadBookings() {
        List<Reservation> reservations = ReservationDAO.getReservationsByUserId(user.getUserId());
        
        tableModel.setRowCount(0);
        
        if (reservations.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No bookings found!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        for (Reservation res : reservations) {
            Object[] row = {
                res.getReservationId(),
                res.getBusId(),
                res.getNumberOfSeats(),
                "₹" + res.getTotalFare(),
                res.getReservationDate(),
                res.getStatus()
            };
            tableModel.addRow(row);
        }
    }
    
    private void cancelSelectedBooking() {
        int selectedRow = bookingsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a booking to cancel!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int reservationId = (int) tableModel.getValueAt(selectedRow, 0);
        int busId = (int) tableModel.getValueAt(selectedRow, 1);
        int seats = (int) tableModel.getValueAt(selectedRow, 2);
        String status = (String) tableModel.getValueAt(selectedRow, 5);
        
        if (status.equals("CANCELLED")) {
            JOptionPane.showMessageDialog(this, "This booking is already cancelled!", "Info", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to cancel this booking?", 
            "Confirm Cancellation", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (ReservationDAO.cancelReservation(reservationId, busId, seats)) {
                JOptionPane.showMessageDialog(this, "Booking cancelled successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                loadBookings();
            } else {
                JOptionPane.showMessageDialog(this, "Cancellation failed!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
