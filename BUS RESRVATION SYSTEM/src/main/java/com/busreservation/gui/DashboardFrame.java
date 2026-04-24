package com.busreservation.gui;

import com.busreservation.model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DashboardFrame extends JFrame {
    private User user;
    private JButton searchBusButton, myBookingsButton, aboutButton, logoutButton;
    
    public DashboardFrame(User user) {
        this.user = user;
        
        setTitle("Bus Reservation System - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(240, 240, 240));
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setLayout(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(600, 80));
        
        JLabel titleLabel = new JLabel("Welcome, " + user.getFullName() + "!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        headerPanel.add(titleLabel, BorderLayout.WEST);
        
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        
        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 2, 20, 20));
        buttonPanel.setBackground(new Color(240, 240, 240));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        
        // Search Buses Button
        searchBusButton = createButton("Search Buses", new Color(0, 153, 0));
        searchBusButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new SearchBusFrame(user);
                dispose();
            }
        });
        buttonPanel.add(searchBusButton);
        
        // My Bookings Button
        myBookingsButton = createButton("My Bookings", new Color(255, 153, 0));
        myBookingsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new MyBookingsFrame(user);
                dispose();
            }
        });
        buttonPanel.add(myBookingsButton);
        
        // About Button
        aboutButton = createButton("About", new Color(102, 102, 102));
        aboutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, 
                    "Bus Reservation System v1.0\n\nEmail: info@busreservation.com\nPhone: +1-800-BUS-INFO", 
                    "About", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        buttonPanel.add(aboutButton);
        
        // Logout Button
        logoutButton = createButton("Logout", new Color(204, 0, 0));
        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LoginFrame();
                dispose();
            }
        });
        buttonPanel.add(logoutButton);
        
        mainPanel.add(buttonPanel, BorderLayout.CENTER);
        
        add(mainPanel);
        setVisible(true);
    }
    
    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setFocusPainted(false);
        return button;
    }
}
