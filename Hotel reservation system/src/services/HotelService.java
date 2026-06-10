package services;

import models.Reservation;
import models.Room;
import models.RoomType;
import utils.DataManager;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class HotelService {
    private List<Room> rooms;
    private List<Reservation> reservations;
    private DataManager dataManager;
    private PaymentService paymentService;

    public HotelService() {
        this.dataManager = new DataManager();
        this.paymentService = new PaymentService();
        this.rooms = dataManager.loadRooms();
        this.reservations = dataManager.loadReservations();

        // Initialize default rooms if the list is empty (first run)
        if (this.rooms.isEmpty()) {
            initializeDefaultRooms();
        }
    }

    private void initializeDefaultRooms() {
        // 5 Standard, 3 Deluxe, 2 Suites
        for (int i = 1; i <= 5; i++) rooms.add(new Room(100 + i, RoomType.STANDARD));
        for (int i = 1; i <= 3; i++) rooms.add(new Room(200 + i, RoomType.DELUXE));
        for (int i = 1; i <= 2; i++) rooms.add(new Room(300 + i, RoomType.SUITE));
        saveData();
    }

    public void viewAvailableRooms() {
        System.out.println("\n--- Available Rooms ---");
        boolean found = false;
        for (Room room : rooms) {
            if (room.isAvailable()) {
                System.out.println(room);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No rooms currently available.");
        }
    }

    public void makeReservation(String guestName, RoomType type, int nights, String paymentMethod) {
        Optional<Room> availableRoom = rooms.stream()
                .filter(r -> r.getType() == type && r.isAvailable())
                .findFirst();

        if (availableRoom.isEmpty()) {
            System.out.println("Sorry, no " + type + " rooms are currently available.");
            return;
        }

        Room room = availableRoom.get();
        double totalAmount = room.getPrice() * nights;
        
        System.out.println("\nTotal amount for " + nights + " nights is $" + totalAmount);
        
        boolean paymentSuccess = paymentService.processPayment(totalAmount, paymentMethod);
        if (paymentSuccess) {
            room.setAvailable(false);
            LocalDate checkIn = LocalDate.now();
            LocalDate checkOut = checkIn.plusDays(nights);
            
            Reservation reservation = new Reservation(guestName, room, checkIn, checkOut, totalAmount);
            reservation.setPaid(true);
            reservations.add(reservation);
            
            saveData();
            
            System.out.println("\nReservation confirmed! Your details:");
            System.out.println(reservation);
        } else {
            System.out.println("Payment failed. Reservation cancelled.");
        }
    }

    public void viewReservations() {
        System.out.println("\n--- Current Reservations ---");
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }
        for (Reservation res : reservations) {
            System.out.println(res);
            System.out.println("-------------------------");
        }
    }

    public void cancelReservation(String reservationId) {
        Optional<Reservation> reservationOpt = reservations.stream()
                .filter(r -> r.getReservationId().equalsIgnoreCase(reservationId))
                .findFirst();

        if (reservationOpt.isPresent()) {
            Reservation reservation = reservationOpt.get();
            
            // Revert room status directly in the actual rooms list
            for (Room room : rooms) {
                if (room.getRoomNumber() == reservation.getRoom().getRoomNumber()) {
                    room.setAvailable(true);
                    break;
                }
            }
            
            reservations.remove(reservation);
            saveData();
            System.out.println("Reservation " + reservationId + " has been successfully cancelled.");
            System.out.println("Refund of $" + reservation.getTotalAmount() + " is being processed.");
        } else {
            System.out.println("Reservation ID not found.");
        }
    }

    private void saveData() {
        dataManager.saveRooms(rooms);
        dataManager.saveReservations(reservations);
    }
}
