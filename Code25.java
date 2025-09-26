import java.util.Date;
import java.util.Calendar;

public class Code25 {
    public static void main(String[] args) {
        Date currentDate = new Date();
        System.out.println("Current date and time (Date): " + currentDate);

        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH) + 1; 
        int day = cal.get(Calendar.DAY_OF_MONTH);
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        int minute = cal.get(Calendar.MINUTE);
        int second = cal.get(Calendar.SECOND);

        System.out.println("Current date and time (Calendar): " + day + "/" + month + "/" + year + 
                           " " + hour + ":" + minute + ":" + second);
    }
}

