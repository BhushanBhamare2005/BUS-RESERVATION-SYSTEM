package com.busreservation.gui;

import com.busreservation.dao.UserDAO;
import com.busreservation.model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SignUpFrame extends JFrame {
    private JTextField fullNameField, emailField, phoneField, usernameField;
    private JPasswordField passwordField, confirmPasswordField;
    private JButton signUpButton, backButton;
    
    public SignUpFrame() {
        setTitle("Bus Reservation System - Sign Up");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Main Panel with scroll
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBackground(new Color(240, 240, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Title
        JLabel titleLabel = new JLabel("CREATE ACCOUNT");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 102, 204));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(titleLabel, gbc);
        
        // Full Name
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = 1;
        JLabel fullNameLabel = new JLabel("Full Name:");
        fullNameLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        mainPanel.add(fullNameLabel, gbc);
        
        gbc.gridx = 1;
        fullNameField = new JTextField(15);
        mainPanel.add(fullNameField, gbc);
        
        // Email
        gbc.gridx = 0;
        gbc.gridy = 2;
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        mainPanel.add(emailLabel, gbc);
        
        gbc.gridx = 1;
        emailField = new JTextField(15);
        mainPanel.add(emailField, gbc);
        
        // Phone
        gbc.gridx = 0;
        gbc.gridy = 3;
        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        mainPanel.add(phoneLabel, gbc);
        
        gbc.gridx = 1;
        phoneField = new JTextField(15);
        mainPanel.add(phoneField, gbc);
        
        // Username
        gbc.gridx = 0;
        gbc.gridy = 4;
        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        mainPanel.add(usernameLabel, gbc);
        
        gbc.gridx = 1;
        usernameField = new JTextField(15);
        mainPanel.add(usernameField, gbc);
        
        // Password
        gbc.gridx = 0;
        gbc.gridy = 5;
        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        mainPanel.add(passwordLabel, gbc);
        
        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        mainPanel.add(passwordField, gbc);
        
        // Confirm Password
        gbc.gridx = 0;
        gbc.gridy = 6;
        JLabel confirmLabel = new JLabel("Confirm Password:");
        confirmLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        mainPanel.add(confirmLabel, gbc);
        
        gbc.gridx = 1;
        confirmPasswordField = new JPasswordField(15);
        mainPanel.add(confirmPasswordField, gbc);
        
        // Sign Up Button
        gbc.gridx = 0;
        gbc.gridy = 7;
        signUpButton = new JButton("Sign Up");
        signUpButton.setFont(new Font("Arial", Font.BOLD, 14));
        signUpButton.setBackground(new Color(0, 153, 0));
        signUpButton.setForeground(Color.WHITE);
        signUpButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        mainPanel.add(signUpButton, gbc);
        
        // Back Button
        gbc.gridx = 1;
        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(new Color(204, 0, 0));
        backButton.setForeground(Color.WHITE);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        mainPanel.add(backButton, gbc);
        
        // Action Listeners
        signUpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSignUp();
            }
        });
        
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new LoginFrame();
                dispose();
            }
        });
        
        add(mainPanel);
        setVisible(true);
    }
    
    private void performSignUp() {
        String fullName = fullNameField.getText();
        String email = emailField.getText();
        String phone = phoneField.getText();
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        
        System.out.println("DEBUG: Sign Up attempt - Username: " + username + ", Email: " + email);
        
        // Validation
        if (fullName.isEmpty() || email.isEmpty() || phone.isEmpty() || 
            username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            System.out.println("DEBUG: Empty fields detected");
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!email.contains("@")) {
            System.out.println("DEBUG: Invalid email format");
            JOptionPane.showMessageDialog(this, "Invalid email format!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            System.out.println("DEBUG: Passwords don't match");
            JOptionPane.showMessageDialog(this, "Passwords do not match!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (password.length() < 6) {
            System.out.println("DEBUG: Password too short");
            JOptionPane.showMessageDialog(this, "Password must be at least 6 characters!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        System.out.println("DEBUG: Checking if username exists: " + username);
        if (UserDAO.usernameExists(username)) {
            System.out.println("DEBUG: Username already exists");
            JOptionPane.showMessageDialog(this, "Username already exists!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        System.out.println("DEBUG: Checking if email exists: " + email);
        if (UserDAO.emailExists(email)) {
            System.out.println("DEBUG: Email already registered");
            JOptionPane.showMessageDialog(this, "Email already registered!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        System.out.println("DEBUG: Attempting to register user...");
        User newUser = new User(fullName, email, phone, username, password);
        if (UserDAO.registerUser(newUser)) {
            System.out.println("DEBUG: User registered successfully!");
            JOptionPane.showMessageDialog(this, "Registration successful!\nYou can now login.", "Success", JOptionPane.INFORMATION_MESSAGE);
            new LoginFrame();
            dispose();
        } else {
            System.out.println("DEBUG: Registration failed");
            JOptionPane.showMessageDialog(this, "Registration failed! Please check:\n- Email is not already registered\n- Username is not taken\n- All fields are valid", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
