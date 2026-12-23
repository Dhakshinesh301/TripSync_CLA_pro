public class UpdateBooking {
    public static void update() {
        System.out.print("Enter Booking ID: ");
        int id = TripSync.sc.nextInt();
        TripSync.sc.nextLine();
        for (TripSync.Booking b : TripSync.list) {
            if (b.bookingId == id && b.status.equals("CONFIRMED")) {
                System.out.print("New Passenger Name: ");
                b.name = TripSync.sc.nextLine();
                System.out.print("New Source: ");
                b.source = TripSync.sc.nextLine();
                System.out.print("New Destination: ");
                b.destination = TripSync.sc.nextLine();
                System.out.print("New Travel Date: ");
                b.date = java.time.LocalDate.parse(TripSync.sc.nextLine());
                System.out.println("Booking Updated!");
                return;
            }
        }
        System.out.println("Booking Not Found or Not Editable");
    }
}