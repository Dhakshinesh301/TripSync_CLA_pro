
import java.io.Serializable;
import java.time.LocalDate;

public class Booking implements Serializable {

    private static final long serialVersionUID = 1L;

    int id;
    String name;
    String source;
    String destination;
    LocalDate date;
    String status;

    public Booking(int id, String name, String source,
                   String destination, LocalDate date) {

        this.id = id;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.date = date;
        this.status = "CONFIRMED";
    }
}
