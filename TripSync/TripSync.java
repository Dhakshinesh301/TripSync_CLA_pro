
import java.util.Scanner;

public class TripSync {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n<--------------------------------- TRIPSYNC --------------------------------->");
            System.out.println("1. Create Booking");
            System.out.println("2. View All Bookings");
            System.out.println("3. View Booking by Date");
            System.out.println("4. Update Booking");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Exit");

            System.out.print("\nEnter Your Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    BookingService.create();
                    break;

                case 2:
                    BookingService.view();
                    break;

                case 3:
                    BookingService.viewByDate();
                    break;

                case 4:
                    BookingService.update();
                    break;

                case 5:
                    BookingService.delete();
                    break;

                case 6:
                    System.out.println("Thank You for Using TripSync!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
