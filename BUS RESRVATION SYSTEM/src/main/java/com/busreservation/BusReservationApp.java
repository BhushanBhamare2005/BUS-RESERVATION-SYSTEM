package com.busreservation;

import com.busreservation.gui.LoginFrame;
import javax.swing.SwingUtilities;

/**
 * Main Entry Point for Bus Reservation System
 */
public class BusReservationApp {
    
    public static void main(String[] args) {
        // Launch the application on EDT (Event Dispatch Thread)
        SwingUtilities.invokeLater(() -> {
            new LoginFrame();
        });
    }
}
