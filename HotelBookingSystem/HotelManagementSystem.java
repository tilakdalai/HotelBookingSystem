package HotelBookingSystem;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HotelManagementSystem {
    private List<Room> rooms;
    private List<Booking> bookings;
    private Scanner scanner;
    private int nextBookingId;

    public HotelManagementSystem() {
        this.rooms = new ArrayList<>();
        this.bookings = new ArrayList<>();
        this.scanner = new Scanner(System.in);
        this.nextBookingId = 1;
        initializeRooms();
    }

    private void initializeRooms() {
        // Standard Rooms 101-120
        for (int i = 101; i <= 120; i++) {
            rooms.add(new Room(i, Room.RoomType.STANDARD));
        }
        // Deluxe Rooms 201-220
        for (int i = 201; i <= 220; i++) {
            rooms.add(new Room(i, Room.RoomType.DELUXE));
        }
        // Suite Rooms 301-310
        for (int i = 301; i <= 310; i++) {
            rooms.add(new Room(i, Room.RoomType.SUITE));
        }
        // Family Rooms 401-410
        for (int i = 401; i <= 410; i++) {
            rooms.add(new Room(i, Room.RoomType.FAMILY));
        }
        System.out.println("✅ Initialized " + rooms.size() + " rooms.");
    }

    public void start() {
        System.out.println("\n🏨 Welcome to NIKI PALACE HOTEL 🏨");
        while (true) {
            showMainMenu();
            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    viewAvailableRooms();
                    break;
                case 2:
                    bookRoom();
                    break;
                case 3:
                    cancelBooking();
                    break;
                case 4:
                    viewAllBookings();
                    break;
                case 5:
                    System.out.println("👋 Thank you for using NIKI Palace Hotel system!");
                    return;
                default:
                    System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }

    private void showMainMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           🏨 NIKI PALACE HOTEL 🏨");
        System.out.println("=".repeat(60));
        System.out.println("1. View Available Rooms");
        System.out.println("2. Book Room");
        System.out.println("3. Cancel Booking");
        System.out.println("4. View All Bookings");
        System.out.println("5. Exit");
        System.out.println("=".repeat(60));
    }

    private void viewAvailableRooms() {
        System.out.print("Filter by type (all/Standard/Deluxe/Suite/Family): ");
        String filter = scanner.nextLine().trim();
        Room.RoomType typeFilter = null;
        if (!filter.equalsIgnoreCase("all")) {
            try {
                typeFilter = Room.RoomType.valueOf(filter.toUpperCase());
            } catch (IllegalArgumentException e) {
                System.out.println("❌ Invalid type! Showing all available.");
            }
        }

        List<Room> available = new ArrayList<>();
        for (Room room : rooms) {
            if (room.isAvailable() && (typeFilter == null || room.getType() == typeFilter)) {
                available.add(room);
            }
        }

        if (available.isEmpty()) {
            System.out.println("No available rooms matching criteria.");
            return;
        }

        System.out.println("\n📋 AVAILABLE ROOMS (" + available.size() + ")");
        System.out.println("-".repeat(50));
        System.out.printf("%-8s | %-10s | %-10s | Status%n", "Room No", "Type", "Price/Night", "");
        System.out.println("-".repeat(50));
        for (Room room : available) {
            System.out.println(room);
        }
        System.out.println();
    }

    private void bookRoom() {
        List<Room> available = new ArrayList<>();
        for (Room room : rooms) {
            if (room.isAvailable()) {
                available.add(room);
            }
        }
        if (available.isEmpty()) {
            System.out.println("❌ No rooms available!");
            return;
        }

        viewAvailableRooms(); // Show list

        System.out.print("Enter room number to book: ");
        int roomNum = getIntInput("");
        Room selectedRoom = null;
        for (Room room : available) {
            if (room.getRoomNumber() == roomNum) {
                selectedRoom = room;
                break;
            }
        }
        if (selectedRoom == null) {
            System.out.println("❌ Room not available or invalid number!");
            return;
        }

        System.out.print("Customer Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("❌ Name required!");
            return;
        }

        System.out.print("Phone Number: ");
        String phone = scanner.nextLine().trim();

        int guests = getIntInput("Number of Guests (1-6): ");
        if (guests < 1 || guests > 6) {
            System.out.println("❌ Invalid guests!");
            return;
        }

        int nights = getIntInput("Number of Nights: ");
        if (nights < 1) {
            System.out.println("❌ Nights must be positive!");
            return;
        }

        // Create booking
        String bookingId = String.format("B%04d", nextBookingId++);
        Booking booking = new Booking(bookingId, name, phone, guests, selectedRoom, nights);
        bookings.add(booking);
        selectedRoom.setAvailable(false);

        // Print receipt
        System.out.println("\n🎫 BOOKING CONFIRMED!");
        System.out.println("=".repeat(50));
        System.out.println("🏨 NIKI PALACE HOTEL");
        System.out.printf("Booking ID: %s | %s%n", 
                         bookingId, booking.getBookingTime().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
        System.out.println("=".repeat(50));
        System.out.print(booking.toReceiptString());
        System.out.println("=".repeat(50));
    }

    private void cancelBooking() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings to cancel.");
            return;
        }

        viewAllBookings();
        System.out.print("Enter Booking ID to cancel: ");
        String id = scanner.nextLine().trim();

        Booking booking = null;
        for (Booking b : bookings) {
            if (b.getBookingId().equalsIgnoreCase(id)) {
                booking = b;
                break;
            }
        }
        if (booking == null) {
            System.out.println("❌ Booking ID not found!");
            return;
        }

        booking.getRoom().setAvailable(true);
        bookings.remove(booking);
        System.out.println("✅ Booking " + id + " cancelled successfully. Room " + booking.getRoom().getRoomNumber() + " is now available.");
    }

    private void viewAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings yet.");
            return;
        }

        System.out.println("\n📋 ALL BOOKINGS (" + bookings.size() + ")");
        System.out.println("-".repeat(90));
        System.out.printf("%-8s | %-20s | %-8s | %-10s | Nights | Total%n", 
                         "ID", "Customer", "Room", "Type", "", "");
        System.out.println("-".repeat(90));
        for (Booking b : bookings) {
            System.out.println(b);
        }
        System.out.println();
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                int value = Integer.parseInt(input);
                return value;
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number!");
            }
        }
    }

    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public static void main(String[] args) {
        new HotelManagementSystem().start();
    }
}

