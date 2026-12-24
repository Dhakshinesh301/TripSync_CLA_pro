import java.io.*;
import java.util.ArrayList;

public class BookingRepository {
    private static final String FILE = "bookings.csv";

    @SuppressWarnings("unchecked")
    public static ArrayList<Booking> read() {
        File file = new File(FILE);
        if (!file.exists()) return new ArrayList<>();

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<Booking>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not read bookings: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static void write(ArrayList<Booking> list) {
        try (ObjectOutputStream out =
                 new ObjectOutputStream(new FileOutputStream(FILE))) {
            out.writeObject(list);
        } catch (IOException e) {
            System.out.println("Could not save bookings: " + e.getMessage());
        }
    }
}
