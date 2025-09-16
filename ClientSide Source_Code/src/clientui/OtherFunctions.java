package clientui;

import java.time.LocalTime;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class OtherFunctions {
    public String Date(){
        LocalDate currentDate = LocalDate.now();
        // Define the desired date format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM_dd_yy");
        // Format the date using the formatter
        String formattedDate = currentDate.format(formatter);
        return formattedDate;
    }
    
    
    public String Time(){
        LocalTime currentTime = LocalTime.now();
        // Define the desired time format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:mm:ss");
        // Format the time using the formatter
         String formattedTime = currentTime.format(formatter);
         return formattedTime;
    
    }
    
}
