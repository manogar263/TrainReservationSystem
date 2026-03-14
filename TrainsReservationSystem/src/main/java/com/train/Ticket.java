package com.train;

public class Ticket {
    private int trainNo;
    private String passengerName;
    private int seats;
    private double totalAmount;
    private String paymentStatus;

    // ✅ Constructor — used when creating a new Ticket in MainApp
    public Ticket(int trainNo, String passengerName, int seats, double totalAmount, String paymentStatus) {
        this.trainNo = trainNo;
        this.passengerName = passengerName;
        this.seats = seats;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
    }

    // ✅ Getter methods (used by TicketDao to access ticket details)
    public int getTrainNo() {
        return trainNo;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public int getSeats() {
        return seats;
    }

    public double getTotalAmount() {
        return totalAmount;   // 👈 This line fixes your “getTotalAmount” error
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }
}
