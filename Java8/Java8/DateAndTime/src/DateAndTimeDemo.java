import java.time.LocalDate;
import java.time.Year;

public class DateAndTimeDemo {
    public static void main(String[] args) {

        System.out.println("Today : "+LocalDate.now());
        LocalDate today=LocalDate.now();
        System.out.println(today.getYear());
        System.out.println(today.getMonth());

        LocalDate birthday=LocalDate.of(2003,10,26);
        System.out.println(birthday.atStartOfDay());
        System.out.println(birthday.atTime(6,00,20));
        System.out.println(birthday.getEra());
        System.out.println(birthday.plusDays(5));

    }
}
