
import java.io.*;
import java.util.ArrayList;

public class BookingRepository {

    static final String FILE_NAME = "bookings.dat";

    // Read bookings from file
    @SuppressWarnings("unchecked")
    public static ArrayList<Booking> read() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try {
            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream(FILE_NAME));

            ArrayList<Booking> list =
                    (ArrayList<Booking>) in.readObject();

            in.close();

            return list;

        } catch (Exception e) {
            System.out.println("Error reading file.");
            return new ArrayList<>();
        }
    }

    // Write bookings into file
    public static void write(ArrayList<Booking> list) {

        try {
            ObjectOutputStream out =
                    new ObjectOutputStream(
                            new FileOutputStream(FILE_NAME));

            out.writeObject(list);

            out.close();

        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }
}
