package lab2;
import java.util.Date;

public class date_demo {
    public static void main(String[] arg) {
        Date d = new Date(); // current date and time

        System.out.println("Current Date and Time: " + d);
        System.out.println("Milliseconds since Jan 1, 1970: " + d.getTime());
        System.out.println("Day of week (0=Sun): " + d.getDay());
        System.out.println("Month (0=Jan): " + d.getMonth());
        System.out.println("Year (since 1900): " + d.getYear());
        System.out.println("Hours: " + d.getHours());
        System.out.println("Minutes: " + d.getMinutes());
        System.out.println("Seconds: " + d.getSeconds());
    }
}
