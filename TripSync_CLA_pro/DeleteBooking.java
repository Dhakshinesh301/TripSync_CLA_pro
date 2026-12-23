public class DeleteBooking {
    public static void delete() {
        System.out.print("Enter Booking ID: ");
        int id = TripSync.sc.nextInt();
        for (TripSync.Booking b : TripSync.list) {
            if (b.bookingId == id) {
                if (b.status.equals("CANCELLED")) {
                    System.out.println("Already Cancelled");
                }
                else if (b.date.isBefore(java.time.LocalDate.now())) {
                    System.out.println("Cancellation Not Allowed");
                }
                else if (b.status.equals("CONFIRMED")) {
                    b.status = "CANCELLED";
                    System.out.println("Booking Cancelled Successfully!");
                }
                return;
            }
        }
        System.out.println("Booking Not Found");
    }
}
