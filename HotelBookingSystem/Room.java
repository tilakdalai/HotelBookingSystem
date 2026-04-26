package HotelBookingSystem;

public class Room {
    public enum RoomType {
        STANDARD(2000),
        DELUXE(3000),
        SUITE(5000),
        FAMILY(4500);

        private final double pricePerNight;

        RoomType(double pricePerNight) {
            this.pricePerNight = pricePerNight;
        }

        public double getPricePerNight() {
            return pricePerNight;
        }
    }

    private final int roomNumber;
    private final RoomType type;
    private final double pricePerNight;
    private boolean available;

    public Room(int roomNumber, RoomType type) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.pricePerNight = type.getPricePerNight();
        this.available = true;
    }

    // Getters
    public int getRoomNumber() { return roomNumber; }
    public RoomType getType() { return type; }
    public double getPricePerNight() { return pricePerNight; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        String status = available ? "✅ Available" : "❌ Booked";
        return String.format("%-8d | %-10s | ₹%-8.0f | %s", 
                            roomNumber, type.name(), pricePerNight, status);
    }
}

