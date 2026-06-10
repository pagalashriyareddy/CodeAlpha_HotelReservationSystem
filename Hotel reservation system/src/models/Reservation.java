package models;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

public class Reservation implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String reservationId;
    private String guestName;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalAmount;
    private boolean isPaid;

    public Reservation(String guestName, Room room, LocalDate checkInDate, LocalDate checkOutDate, double totalAmount) {
        this.reservationId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.guestName = guestName;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.totalAmount = totalAmount;
        this.isPaid = false;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }

    @Override
    public String toString() {
        return "Reservation ID: " + reservationId + "\n" +
               "Guest Name: " + guestName + "\n" +
               "Room: " + room.getRoomNumber() + " (" + room.getType() + ")\n" +
               "Check-in: " + checkInDate + "\n" +
               "Check-out: " + checkOutDate + "\n" +
               "Total Amount: $" + totalAmount + "\n" +
               "Status: " + (isPaid ? "Paid" : "Pending");
    }
}
