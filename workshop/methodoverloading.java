// MethodOverloadingExample.java
//Same method name, but different parameters inside the same class.
class TicketBooking {
    
    // Method 1: Book ticket using event name
    public void bookTicket(String eventName) {
        System.out.println("Ticket booked for event: " + eventName);
    }

    // Method 2: Book ticket using event name and number of seats
    public void bookTicket(String eventName, int seats) {
        System.out.println(seats + " tickets booked for event: " + eventName);
    }

    // Method 3: Book ticket using event name, seats, and seat type
    public void bookTicket(String eventName, int seats, String seatType) {
        System.out.println(seats + " " + seatType + " tickets booked for event: " + eventName);
    }
}

public class methodverloading {
    public static void main(String[] args) {
        TicketBooking booking = new TicketBooking();

        booking.bookTicket("Music Fest");
        booking.bookTicket("Tech Talk", 2);
        booking.bookTicket("Drama Night", 4, "VIP");
    }
}
