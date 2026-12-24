
import java.util.ArrayList;
import java.time.LocalDate;

public class BookingService {

    // CREATE BOOKING
    public static void create() {

        ArrayList<Booking> list = BookingRepository.read();

        System.out.print("Enter Passenger Name: ");
        String name = TripSync.sc.nextLine();

        System.out.print("Enter Source: ");
        String source = TripSync.sc.nextLine();

        System.out.print("Enter Destination: ");
        String destination = TripSync.sc.nextLine();

        System.out.print("Enter Travel Date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(TripSync.sc.nextLine());

        int id = 101;

        for (Booking b : list) {
            if (b.id >= id) {
                id = b.id + 1;
            }
        }

        Booking b = new Booking(id, name, source,
                destination, date);

        list.add(b);

        BookingRepository.write(list);

        System.out.println("Booking Created Successfully!");
        System.out.println("Booking ID: " + id);
    }


    // VIEW ALL BOOKINGS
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


    // VIEW BOOKING BY DATE
    public static void viewByDate() {

        ArrayList<Booking> list = BookingRepository.read();

        System.out.print("Enter date (YYYY-MM-DD): ");
        LocalDate dt = LocalDate.parse(TripSync.sc.nextLine());

        boolean found = false;

        for (Booking b : list) {

            if (b.date.equals(dt)) {

                System.out.println("\nID: " + b.id
                        + "\nName: " + b.name
                        + "\nFrom: " + b.source
                        + "\nTo: " + b.destination
                        + "\nDate: " + b.date
                        + "\nStatus: " + b.status);

                found = true;
            }
        }

        if (!found) {
            System.out.println("No bookings found on this date.");
        }
    }


    // UPDATE BOOKING
    public static void update() {

        ArrayList<Booking> list = BookingRepository.read();

        System.out.print("Enter Booking ID: ");
        int id = TripSync.sc.nextInt();
        TripSync.sc.nextLine();

        for (Booking b : list) {

            if (b.id == id && b.status.equals("CONFIRMED")) {

                System.out.print("Enter New Name: ");
                b.name = TripSync.sc.nextLine();

                System.out.print("Enter New Source: ");
                b.source = TripSync.sc.nextLine();

                System.out.print("Enter New Destination: ");
                b.destination = TripSync.sc.nextLine();

                System.out.print("Enter New Date (YYYY-MM-DD): ");
                b.date = LocalDate.parse(TripSync.sc.nextLine());

                BookingRepository.write(list);

                System.out.println("Booking Updated Successfully!");
                return;
            }
        }

        System.out.println("Booking Not Found or Not Editable.");
    }


    // CANCEL BOOKING
    public static void delete() {

        ArrayList<Booking> list = BookingRepository.read();

        System.out.print("Enter Booking ID: ");
        int id = TripSync.sc.nextInt();
        TripSync.sc.nextLine();

        for (Booking b : list) {

            if (b.id == id) {

                if (b.status.equals("CANCELLED")) {

                    System.out.println("Booking Already Cancelled.");

                } else if (b.date.isBefore(LocalDate.now())) {

                    System.out.println("Cancellation Not Allowed.");

                } else {

                    b.status = "CANCELLED";

                    BookingRepository.write(list);

                    System.out.println("Booking Cancelled Successfully!");
                }

                return;
            }
        }

        System.out.println("Booking Not Found.");
    }
}
