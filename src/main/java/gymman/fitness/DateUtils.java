package gymman.fitness;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;

public class DateUtils {

    /**
     * Get a diff between two dates
     * @param date1 the oldest date
     * @param date2 the newest date
     * @param timeUnit the unit in which you want the diff
     * @return the diff value, in the provided unit
     */
    public static long getDateDiff(Date date1, Date date2, TimeUnit timeUnit) {
        long diffInMillies = date2.getTime() - date1.getTime();
        /*return timeUnit.convert(diffInMillies, timeUnit); */
        return diffInMillies/86400000;
    }


    public static Date convertToDateViaInstant(LocalDate dateToConvert) {
        return java.util.Date.from(dateToConvert.atStartOfDay()
          .atZone(ZoneId.systemDefault())
          .toInstant());
    }

    public static LocalDate convertToLocalDateViaInstant(Date dateToConvert) {
        return dateToConvert.toInstant()
          .atZone(ZoneId.systemDefault())
          .toLocalDate();
    }

    public static long daysBetweenLocalDates(LocalDate d1, LocalDate d2) {
        return DateUtils.getDateDiff(DateUtils.convertToDateViaInstant(d1), DateUtils.convertToDateViaInstant(d2), TimeUnit.DAYS);
    }

    public static long daysBetweenDates(Date d1, Date d2) {
        return DateUtils.getDateDiff(d1, d2, TimeUnit.DAYS);
    }

    public static String parseDateToString(Date d) {
        return new SimpleDateFormat("MM/dd/yyyy").format(d);
    }

    public static Date parseDateFromString(String date) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(date);
        } catch (ParseException e) {
            return null;
        }
    }

}
