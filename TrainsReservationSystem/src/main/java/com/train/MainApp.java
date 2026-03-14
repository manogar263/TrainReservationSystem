package com.train;

import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TrainDao trainDao = new TrainDao();
        TicketDao ticketDao = new TicketDao();

        while (true) {
            System.out.println("\n🚆 TRAIN RESERVATION SYSTEM 🚆");
            System.out.println("1️⃣ Add Train");
            System.out.println("2️⃣ View All Trains");
            System.out.println("3️⃣ Book Ticket");
            System.out.println("4️⃣ Exit");
            System.out.print("👉 Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Train No: ");
                    int no = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Train Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Source: ");
                    String src = sc.nextLine();
                    System.out.print("Enter Destination: ");
                    String dest = sc.nextLine();
                    System.out.print("Enter Ticket Price: ");
                    double price = sc.nextDouble();
                    Train t = new Train(no, name, src, dest, price);
                    trainDao.addTrain(t);
                }

                case 2 -> {
                    List<Train> trains = trainDao.getAllTrains();
                    System.out.printf("%-10s %-20s %-15s %-15s %-10s%n",
                            "TrainNo", "TrainName", "Source", "Destination", "Price");
                    System.out.println("-------------------------------------------------------------");
                    for (Train tr : trains) {
                        System.out.printf("%-10d %-20s %-15s %-15s %-10.2f%n",
                                tr.getTrainNo(), tr.getTrainName(), tr.getSource(),
                                tr.getDestination(), tr.getPrice());
                    }
                }

                case 3 -> {
                    System.out.print("Enter Train No to Book: ");
                    int trainNo = sc.nextInt(); sc.nextLine();
                    Train selectedTrain = trainDao.getTrainByNumber(trainNo);
                    if (selectedTrain == null) {
                        System.out.println("❌ Train not found!");
                        break;
                    }

                    System.out.print("Enter Passenger Name: ");
                    String passengerName = sc.nextLine();
                    System.out.print("Enter Number of Seats: ");
                    int seats = sc.nextInt(); sc.nextLine();

                    double total = selectedTrain.getPrice() * seats;
                    System.out.println("💰 Total Amount: ₹" + total);
                    System.out.print("Confirm Payment (yes/no): ");
                    String pay = sc.nextLine();
                    String status = pay.equalsIgnoreCase("yes") ? "Paid" : "Pending";

                    Ticket ticket = new Ticket(trainNo, passengerName, seats, total, status);
                    ticketDao.bookTicket(ticket);

                    if (status.equalsIgnoreCase("Paid")) {
                        System.out.println("\n--- 🎫 Ticket Details ---");
                        System.out.println("Train: " + selectedTrain.getTrainName());
                        System.out.println("Passenger: " + passengerName);
                        System.out.println("Seats: " + seats);
                        System.out.println("Total: ₹" + total);
                        System.out.println("Payment: " + status);
                        System.out.println("---------------------------");
                    }
                }

                case 4 -> {
                    System.out.println("👋 Thank you for using Train Reservation System!");
                    DBConnection.closeConnection();
                    System.exit(0);
                }

                default -> System.out.println("⚠️ Invalid choice! Try again.");
            }
        }
    }
}
