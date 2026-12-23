public class ReadViewBooking {
    public static void view() {
        if (TripSync.list.isEmpty()) {
            System.out.println("No Bookings Found");
            return;
        }
        for (TripSync.Booking b : TripSync.list) {
            System.out.println("\nBooking ID: " + b.bookingId);
            System.out.println("Name: " + b.name);
            System.out.println("Source: " + b.source);
            System.out.println("Destination: " + b.destination);
            System.out.println("Date: " + b.date);
            System.out.println("Status: " + b.status);
        }
    }
}
