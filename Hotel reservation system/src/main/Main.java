package main;

import models.RoomType;
import services.HotelService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HotelService hotelService = new HotelService();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=========================================");
        System.out.println("   Welcome to Hotel Reservation System   ");
        System.out.println("=========================================");

        while (running) {
            System.out.println("\nMain Menu:");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Make a Reservation");
            System.out.println("3. View All Reservations");
            System.out.println("4. Cancel a Reservation");
            System.out.println("5. Exit");
            System.out.print("Please select an option: ");

            String choiceStr = scanner.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    hotelService.viewAvailableRooms();
                    break;
                case 2:
                    System.out.print("Enter Guest Name: ");
                    String name = scanner.nextLine();
                    System.out.println("Room Types: 1. STANDARD ($100), 2. DELUXE ($200), 3. SUITE ($350)");
                    System.out.print("Select Room Type (1-3): ");
                    String typeChoice = scanner.nextLine();
                    RoomType type;
                    if ("1".equals(typeChoice)) type = RoomType.STANDARD;
                    else if ("2".equals(typeChoice)) type = RoomType.DELUXE;
                    else if ("3".equals(typeChoice)) type = RoomType.SUITE;
                    else {
                        System.out.println("Invalid Room Type.");
                        break;
                    }
                    
                    System.out.print("Number of Nights: ");
                    int nights;
                    try {
                        nights = Integer.parseInt(scanner.nextLine());
                        if(nights <= 0) throw new NumberFormatException();
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number of nights.");
                        break;
                    }

                    System.out.print("Payment Method (e.g., Credit Card, PayPal): ");
                    String payment = scanner.nextLine();

                    hotelService.makeReservation(name, type, nights, payment);
                    break;
                case 3:
                    hotelService.viewReservations();
                    break;
                case 4:
                    System.out.print("Enter Reservation ID to Cancel: ");
                    String resId = scanner.nextLine();
                    hotelService.cancelReservation(resId);
                    break;
                case 5:
                    System.out.println("Thank you for using Hotel Reservation System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
        scanner.close();
    }
}
