package com.train;

public class Train {
    private int trainNo;
    private String trainName;
    private String source;
    private String destination;
    private double price;

    public Train(int trainNo, String trainName, String source, String destination, double price) {
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.price = price;
    }

    public int getTrainNo() { return trainNo; }
    public String getTrainName() { return trainName; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public double getPrice() { return price; }
}
