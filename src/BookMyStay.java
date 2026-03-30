import java.util.*;

class Room {
    int roomId;
    String type;
    boolean isBooked;

    public Room(int roomId, String type) {
        this.roomId = roomId;
        this.type = type;
        this.isBooked = false;
    }
}

// Booking class
class Booking {
    int bookingId;
    String customerName;
    Room room;

    public Booking(int bookingId, String customerName, Room room) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.room = room;
    }
}

// Main System
class HotelManagementSystem {

    private Map<Integer, Room> rooms = new HashMap<>(); // ensures uniqueness
    private Map<Integer, Booking> bookings = new HashMap<>();
    private Queue<String> waitingQueue = new LinkedList<>(); // FIFO

    private int bookingCounter = 1;

    // Add rooms
    public void addRoom(int id, String type) {
        rooms.put(id, new Room(id, type));
    }

    // View available rooms
    public void viewAvailableRooms() {
        for (Room r : rooms.values()) {
            if (!r.isBooked) {
                System.out.println("Room ID: " + r.roomId + ", Type: " + r.type);
            }
        }
    }

    // Book room
    public void bookRoom(String customerName, int roomId) {
        Room room = rooms.get(roomId);

        if (room == null) {
            System.out.println("Room does not exist.");
            return;
        }

        if (room.isBooked) {
            System.out.println("Room already booked. Adding to waiting list...");
            waitingQueue.add(customerName);
            return;
        }

        room.isBooked = true;
        Booking booking = new Booking(bookingCounter++, customerName, room);
        bookings.put(booking.bookingId, booking);

        System.out.println("Booking successful! Booking ID: " + booking.bookingId);
    }

    // Cancel booking
    public void cancelBooking(int bookingId) {
        Booking booking = bookings.get(bookingId);

        if (booking == null) {
            System.out.println("Invalid Booking ID");
            return;
        }

        booking.room.isBooked = false;
        bookings.remove(bookingId);

        System.out.println("Booking cancelled.");

        // Assign to waiting list (FIFO)
        if (!waitingQueue.isEmpty()) {
            String nextCustomer = waitingQueue.poll();
            bookRoom(nextCustomer, booking.room.roomId);
        }
    }

    // View bookings
    public void viewBookings() {
        for (Booking b : bookings.values()) {
            System.out.println("Booking ID: " + b.bookingId +
                    ", Customer: " + b.customerName +
                    ", Room: " + b.room.roomId);
        }
    }
}

// Driver class
public class BookMyStay {
    public static void main(String[] args) {
        HotelManagementSystem system = new HotelManagementSystem();

        // Adding rooms
        system.addRoom(101, "Single");
        system.addRoom(102, "Double");
        system.addRoom(103, "Suite");

        // Demo operations
        system.viewAvailableRooms();

        system.bookRoom("Alice", 101);
        system.bookRoom("Bob", 101); // goes to waiting queue

        system.viewBookings();

        system.cancelBooking(1); // assigns to Bob

        system.viewBookings();
    }
}
