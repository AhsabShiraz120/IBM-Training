import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;

public class DateTimeDemo {

    public static void main(String[] args) {

        LocalDate date = LocalDate.now();
        System.out.println("Date: " + date);

        LocalTime time = LocalTime.now();
        System.out.println("Time: " + time);

        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println("Date and Time: " + dateTime);

        ZonedDateTime zone = ZonedDateTime.now();
        System.out.println("Date, Time and Zone: " + zone);
    }
} 