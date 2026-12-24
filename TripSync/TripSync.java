import java.util.Scanner;

public class TripSync {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== TRIPSYNC =====");
            System.out.println("1. Create Booking");
            System.out.println("2. View Bookings");
            System.out.println("3. Update Booking");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1: BookingService.create(); break;
                    case 2: BookingService.view(); break;
                    case 3: BookingService.update(); break;
                    case 4: BookingService.delete(); break;
                    case 5: System.out.println("Thank you!"); break;
                    default: System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please try again.");
                choice = 0;
            }
        } while (choice != 5);

        sc.close();
    }
}
