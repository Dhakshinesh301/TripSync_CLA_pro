import java.time.LocalDate;
import java.util.ArrayList;

public class BookingService {

    public static void create() {
        ArrayList<Booking> list = BookingRepository.read();

        System.out.print("Passenger name: ");
        String name = TripSync.sc.nextLine();
        System.out.print("Source: ");
        String source = TripSync.sc.nextLine();
        System.out.print("Destination: ");
        String destination = TripSync.sc.nextLine();
        System.out.print("Travel date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(TripSync.sc.nextLine());

        int id = 101;
        for (Booking b : list) {
            if (b.id >= id) id = b.id + 1;
        }

        Booking b = new Booking(id, name, source, destination, date);
        list.add(b);
        BookingRepository.write(list);
        System.out.println("Booking saved. ID: " + id);
    }

    public static void view() {
        ArrayList<Booking> list = BookingRepository.read();

        if (list.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking b : list) {
            System.out.println("\nID: " + b.id
                    + "\nName: " + b.name
                    + "\nFrom: " + b.source
                    + "\nTo: " + b.destination
                    + "\nDate: " + b.date
                    + "\nStatus: " + b.status);
        }
    }

    public static void update() {
        ArrayList<Booking> list = BookingRepository.read();
        System.out.print("Enter booking ID: ");
        int id = Integer.parseInt(TripSync.sc.nextLine());

        for (Booking b : list) {
            if (b.id == id && b.status.equals("CONFIRMED")) {
                System.out.print("New passenger name: ");
                b.name = TripSync.sc.nextLine();
                System.out.print("New source: ");
                b.source = TripSync.sc.nextLine();
                System.out.print("New destination: ");
                b.destination = TripSync.sc.nextLine();
                System.out.print("New travel date (YYYY-MM-DD): ");
                b.date = LocalDate.parse(TripSync.sc.nextLine());

                BookingRepository.write(list);
                System.out.println("Booking updated.");
                return;
            }
        }
        System.out.println("Booking not found or not editable.");
    }

    public static void delete() {
        ArrayList<Booking> list = BookingRepository.read();
        System.out.print("Enter booking ID: ");
        int id = Integer.parseInt(TripSync.sc.nextLine());

        for (Booking b : list) {
            if (b.id == id) {
                if (b.status.equals("CANCELLED")) {
                    System.out.println("Booking already cancelled.");
                } else if (b.date.isBefore(LocalDate.now())) {
                    System.out.println("Past bookings cannot be cancelled.");
                } else {
                    b.status = "CANCELLED";
                    BookingRepository.write(list);
                    System.out.println("Booking cancelled.");
                }
                return;
            }
        }
        System.out.println("Booking not found.");
    }
}
