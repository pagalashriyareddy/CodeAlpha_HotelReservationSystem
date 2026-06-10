package utils;

import models.Reservation;
import models.Room;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataManager {

    private static final String ROOMS_FILE = "data/rooms.dat";
    private static final String RESERVATIONS_FILE = "data/reservations.dat";

    public DataManager() {
        File dataDir = new File("data");
        if (!dataDir.exists()) {
            dataDir.mkdir();
        }
    }

    public void saveRooms(List<Room> rooms) {
        saveData(rooms, ROOMS_FILE);
    }

    @SuppressWarnings("unchecked")
    public List<Room> loadRooms() {
        List<Room> rooms = (List<Room>) loadData(ROOMS_FILE);
        return rooms != null ? rooms : new ArrayList<>();
    }

    public void saveReservations(List<Reservation> reservations) {
        saveData(reservations, RESERVATIONS_FILE);
    }

    @SuppressWarnings("unchecked")
    public List<Reservation> loadReservations() {
        List<Reservation> reservations = (List<Reservation>) loadData(RESERVATIONS_FILE);
        return reservations != null ? reservations : new ArrayList<>();
    }

    private void saveData(Object data, String filePath) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))) {
            oos.writeObject(data);
        } catch (IOException e) {
            System.err.println("Error saving data to " + filePath + ": " + e.getMessage());
        }
    }

    private Object loadData(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            return null;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data from " + filePath + ": " + e.getMessage());
            return null;
        }
    }
}
