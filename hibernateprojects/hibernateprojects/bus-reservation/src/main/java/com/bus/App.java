package com.bus;

import com.bus.service.ReservationService;
import com.bus.util.HibernateUtil;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            ReservationService service = new ReservationService();

            while (true) {
                System.out.println("\n--- Bus Ticket Reservation ---");
                System.out.println("1. Add Bus");
                System.out.println("2. List Buses");
                System.out.println("3. Book Ticket");
                System.out.println("4. View Tickets");
                System.out.println("5. Exit");
                System.out.print("Choose: ");
                int choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1 -> {
                        System.out.print("Bus Name: ");
                        String name = sc.nextLine();
                        System.out.print("Total Seats: ");
                        int seats = sc.nextInt();
                        service.addBus(name, seats);
                    }
                    case 2 -> service.listBuses();
                    case 3 -> {
                        System.out.print("Bus ID: ");
                        int busId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Passenger Name: ");
                        String passenger = sc.nextLine();
                        service.bookTicket(busId, passenger);
                    }
                    case 4 -> {
                        System.out.print("Bus ID: ");
                        int busId = sc.nextInt();
                        service.viewTickets(busId);
                    }
                    case 5 -> {
                        System.out.println("Exiting...");
                        HibernateUtil.shutdown(); // Proper shutdown
                        return;
                    }
                    default -> System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
