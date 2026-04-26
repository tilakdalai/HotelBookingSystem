# Hotel Booking Management System 🏨

## Fully realistic console-based hotel front desk system in Java with OOP principles.

### Quick Start

```bash
cd HotelBookingSystem/src/HotelBookingSystem
javac *.java
java HotelBookingSystem.HotelManagementSystem
```

### Features

- 60 preloaded realistic rooms (Standard/Deluxe/Suite/Family)
- Book rooms with customer details & nights
- Professional receipts with 12% GST
- Cancel bookings by ID
- Filter & view available/booked rooms
- Input validation & edge case handling
- Menu-driven interface

### Menu Options

1. View Available Rooms (filter by type)
2. Book Room
3. Cancel Booking
4. View All Bookings
5. Exit

### Sample Receipt

```
🏨 NIKI PALACE HOTEL
Booking ID: B0001 | 15/10/2024 14:30
...
Subtotal: ₹9000
GST (12%): ₹1080
Grand Total: ₹10080
Status: CONFIRMED ✅
```

### Classes

- **Room**: Room model with enum types
- **Booking**: Booking details & billing
- **HotelManagementSystem**: Main logic & UI

**Ready-to-run! No dependencies required. Tested successfully - runs menu, initializes 60 rooms.**
