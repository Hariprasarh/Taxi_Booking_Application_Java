package com.CompleteApplication;
import java.util.*;

public class TaxiBookingSystem {
    static List<Taxi> taxis = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static int customerCount = 1;

    public static void main(String[] args) {
        System.out.println("Enter the number of taxis: ");
        int numTaxis = sc.nextInt();
        initializeTaxies(numTaxis);

        while (true) {
            System.out.println("1. Book Taxi\n2. Display Taxi Details \n3. Exit");
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    bookTaxi();
                    break;
                case 2:
                    displayTaxiDetails();
                    break;
                case 3:
                    System.out.println("Exiting........");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    public static void initializeTaxies(int n) {
        for (int i = 1; i <= n; i++) {
            taxis.add(new Taxi(i));
        }
    }

    public static void bookTaxi() {
        int customerId = customerCount++;

        System.out.println("Enter Pickup Point (A-Z) :");
        char pickUp = sc.next().toUpperCase().charAt(0);

        System.out.println("Enter Drop Point (A-Z) :");
        char drop = sc.next().toUpperCase().charAt(0);

        System.out.println("Enter Pickup Time (in hours) :");
        int pickUpTime = sc.nextInt();

        Taxi selectedTaxi = null;
        int minDistance = Integer.MAX_VALUE;

        for (Taxi taxi : taxis) {
            if (taxi.isAvailable(pickUpTime)) {
                int distance = Math.abs(taxi.currentPoint - pickUp);
                if (distance < minDistance || 
                   (distance == minDistance && taxi.totalEarning < selectedTaxi.totalEarning)) {
                    selectedTaxi = taxi;
                    minDistance = distance;
                }
            }
        }

        if (selectedTaxi == null) {
            System.out.println("Booking rejected. No taxis available.");
            return;
        }

        int dropTime = pickUpTime + Math.abs(drop - pickUp);
        int amount = selectedTaxi.calculateEarnings(pickUp, drop);
        int bookingId = selectedTaxi.bookings.size() + 1;

        Booking booking = new Booking(bookingId, customerId, pickUpTime, dropTime,amount,pickUp,drop);
        selectedTaxi.addBooking(booking);
        System.out.println("Taxi-" + selectedTaxi.id + " is allocated.");
    }

    public static void displayTaxiDetails() {
        for (Taxi taxi : taxis) {
            System.out.println("Taxi-" + taxi.id + " Total Earning: Rs." + taxi.totalEarning);

            System.out.printf("%-10s %-10s %-5s %-5s %-12s %-9s %-6s%n",
                    "BookingID", "CustomerID", "From", "To", "PickUp", "Drop", "Amount");

            for (Booking booking : taxi.bookings) {
                System.out.printf("%-10d %-10d %-5c %-5c %-12d %-9d %-6d%n",
                        booking.bookingId, booking.customerId, booking.from, booking.to,
                        booking.pickUpTime, booking.dropTime, booking.amount);
            }
        }
    }
}
