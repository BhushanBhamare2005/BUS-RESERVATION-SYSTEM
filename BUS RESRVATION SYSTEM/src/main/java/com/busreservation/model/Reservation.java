package com.busreservation.model;

import java.time.LocalDateTime;

public class Reservation {
    private int reservationId;
    private int userId;
    private int busId;
    private LocalDateTime reservationDate;
    private int numberOfSeats;
    private double totalFare;
    private String seatNumbers;
    private String status;
    
    // Constructor
    public Reservation() {}
    
    public Reservation(int userId, int busId, int numberOfSeats, double totalFare, String seatNumbers) {
        this.userId = userId;
        this.busId = busId;
        this.numberOfSeats = numberOfSeats;
        this.totalFare = totalFare;
        this.seatNumbers = seatNumbers;
        this.status = "CONFIRMED";
    }
    
    public Reservation(int reservationId, int userId, int busId, LocalDateTime reservationDate,
                       int numberOfSeats, double totalFare, String seatNumbers, String status) {
        this.reservationId = reservationId;
        this.userId = userId;
        this.busId = busId;
        this.reservationDate = reservationDate;
        this.numberOfSeats = numberOfSeats;
        this.totalFare = totalFare;
        this.seatNumbers = seatNumbers;
        this.status = status;
    }
    
    // Getters and Setters
    public int getReservationId() {
        return reservationId;
    }
    
    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }
    
    public int getUserId() {
        return userId;
    }
    
    public void setUserId(int userId) {
        this.userId = userId;
    }
    
    public int getBusId() {
        return busId;
    }
    
    public void setBusId(int busId) {
        this.busId = busId;
    }
    
    public LocalDateTime getReservationDate() {
        return reservationDate;
    }
    
    public void setReservationDate(LocalDateTime reservationDate) {
        this.reservationDate = reservationDate;
    }
    
    public int getNumberOfSeats() {
        return numberOfSeats;
    }
    
    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }
    
    public double getTotalFare() {
        return totalFare;
    }
    
    public void setTotalFare(double totalFare) {
        this.totalFare = totalFare;
    }
    
    public String getSeatNumbers() {
        return seatNumbers;
    }
    
    public void setSeatNumbers(String seatNumbers) {
        this.seatNumbers = seatNumbers;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId=" + reservationId +
                ", userId=" + userId +
                ", busId=" + busId +
                ", numberOfSeats=" + numberOfSeats +
                ", totalFare=" + totalFare +
                ", status='" + status + '\'' +
                '}';
    }
}
