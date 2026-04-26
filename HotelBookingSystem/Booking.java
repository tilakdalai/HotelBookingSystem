package HotelBookingSystem;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Booking {
    private final String bookingId;
    private final String customerName;
    private final String phone;
    private final int numGuests;
    private final Room room;
    private final int nights;
    private final double totalAmount;
    private final LocalDateTime bookingTime;

    public Booking(String bookingId, String customerName, String phone, int numGuests, 
                   Room room, int nights) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.phone = phone;
        this.numGuests = numGuests;
        this.room = room;
        this.nights = nights;
        this.bookingTime = LocalDateTime.now();
        this.totalAmount = calculateTotal(room.getPricePerNight(), nights);
    }

    private double calculateTotal(double pricePerNight, int nights) {
        double subtotal = pricePerNight * nights;
        double gst = subtotal * 0.12; // 12% GST
        return subtotal + gst;
    }

    // Getters
    public String getBookingId() { return bookingId; }
    public String getCustomerName() { return customerName; }
    public String getPhone() { return phone; }
    public int getNumGuests() { return numGuests; }
    public Room getRoom() { return room; }
    public int getNights() { return nights; }
    public double getTotalAmount() { return totalAmount; }
    public LocalDateTime getBookingTime() { return bookingTime; }

    @Override
    public String toString() {
        return String.format("%-8s | %-20s | %-8d | %-10s | %-5d | ₹%-8.0f | %s", 
                            bookingId, customerName, room.getRoomNumber(), 
                            room.getType().name(), nights, totalAmount,
                            bookingTime.format(DateTimeFormatter.ofPattern("dd/MM HH:mm")));
    }

    public String toReceiptString() {
        double subtotal = room.getPricePerNight() * nights;
        double gst = totalAmount - subtotal;
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format(
            "Booking ID:     %s%n" +
            "Guest Name:     %s%n" +
            "Phone:          %s%n" +
            "Room Number:    %d%n" +
            "Room Type:      %s%n" +
            "Nights:         %d%n" +
            "Price/Night:    ₹%.0f%n" +
            "------------------------%n" +
            "Subtotal:       ₹%.0f%n" +
            "GST (12%%):      ₹%.0f%n" +
            "Grand Total:    ₹%.0f%n" +
            "------------------------%n" +
            "Status: CONFIRMED ✅%n",
            bookingId, customerName, phone, room.getRoomNumber(), room.getType().name(),
            nights, room.getPricePerNight(), subtotal, gst, totalAmount
        );
    }
}

