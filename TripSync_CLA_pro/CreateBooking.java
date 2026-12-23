import java.time.LocalDate;
public class CreateBooking {
    public static void create() {
        System.out.print("Passenger Name: ");
        String name = TripSync.sc.nextLine();
        System.out.print("Source: ");
        String source = TripSync.sc.nextLine();
        System.out.print("Destination: ");
        String destination = TripSync.sc.nextLine();
        System.out.print("Travel Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(TripSync.sc.nextLine());
        TripSync.Booking b = new TripSync.Booking(TripSync.id++, name, source, destination, date);
        TripSync.list.add(b);
        System.out.println("Booking Created!");
        System.out.println("Booking ID: " + b.bookingId);
    }
}