import java.util.*;
import java.time.LocalDate;
public class TripSync {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Booking> list = new ArrayList<>();
    static int id = 101;
    static class Booking {
        int bookingId;
        String name, source, destination, status;
        LocalDate date;
        Booking(int id, String n, String s, String d, LocalDate dt) {
            bookingId = id;
            name = n;
            source = s;
            destination = d;
            date = dt;
            status = "CONFIRMED";
        }
    }
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("1. Create Booking");
            System.out.println("2. View Booking");
            System.out.println("3. Update Booking");
            System.out.println("4. Delete Booking");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1: CreateBooking.create(); break;
                case 2: ReadViewBooking.view(); break;
                case 3: UpdateBooking.update(); break;
                case 4: DeleteBooking.delete(); break;
                case 5: System.out.println("Thank You!"); break;
                default: System.out.println("Invalid Choice");
            }
        } while (choice != 5);
    }
}