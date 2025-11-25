package basicPrograms;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;

public class TodayDate {

    public static void main(String[] args) {
        LocalDateTime dateAndTime = LocalDateTime.now();
        LocalDateTime userDateAndTime = LocalDateTime.of(2025,11,25,14,23,55);
        boolean isDateTimeCorrect = dateAndTime.equals(userDateAndTime);
        System.out.println(dateAndTime);
        System.out.println(isDateTimeCorrect);

        LocalDate onlyDate = LocalDate.now();
        LocalDate userDate = LocalDate.of(2025, 11,25);
        System.out.println("Only Date: "+ onlyDate);
        System.out.println(onlyDate.equals(userDate));

    }
}
