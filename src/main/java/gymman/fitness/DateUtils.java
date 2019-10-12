package gymman.fitness;

import java.text.*;
import java.time.*;
import java.util.*;
import java.util.concurrent.*;

/**
 *
 * Date utility class to offer operations with dates.
 *
 */
//final, because it's not supposed to be subclassed
public final class DateUtils {

    private DateUtils() {
        // private constructor to avoid unnecessary instantiation of the class
    }

    private static long getDateDiff(final Date date1, final Date date2, final TimeUnit timeUnit) {
        final long diffInMillies = date2.getTime() - date1.getTime();
       // System.out.println("In Millies : "+ diffInMillies + " and in days : "+ timeUnit.convert(diffInMillies, TimeUnit.MILLISECONDS));
         return timeUnit.convert(diffInMillies, TimeUnit.MILLISECONDS);
        //return diffInMillies / 86400000;
    }

    /**
    *
    * Method to get the difference between two local dates.
    *
    * @param date1 the oldest date
    * @param date2 the newest date
    * @return the difference value, in the provided unit
    *
    */
   public static long daysBetweenLocalDates(final LocalDate date1, final LocalDate date2) {
       Date fromDate = DateUtils.convertToDateViaInstant(date1);
       Date toDate =  DateUtils.convertToDateViaInstant(date2);
       return getDateDiff(fromDate, toDate, TimeUnit.DAYS);
   }


    /**
     *
     * Method to convert LocalDate to Date.
     *
     * @param dateToConvert: local date to be converted
     * @return date
     *
     */
    public static Date convertToDateViaInstant(final LocalDate dateToConvert) {
        return java.util.Date.from(
                dateToConvert.atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     *
     * Method to convert Date to LocalDate.
     *
     * @param dateToConvert: date to be converted
     * @return localDate
     *
     */
    public static LocalDate convertToLocalDateViaInstant(final Date dateToConvert) {
        return dateToConvert.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }


    /**
     *
     * Method to get the difference between two dates.
     *
     * @param date1 the oldest date
     * @param date2 the newest date
     * @return the difference value, in the provided unit
     *
     */
    public static long daysBetweenDates(final Date date1, final Date date2) {
        return DateUtils.getDateDiff(date1, date2, TimeUnit.DAYS);
    }

    /**
     *
     * Method to convert a date in a string format.
     *
     * @param date: date to be converted
     * @return date in the string format
     *
     */
    public static String parseDateToString(final Date date) {
        return new SimpleDateFormat("MM/dd/yyyy").format(date);
    }

    /**
     *
     * Method to convert a string in a date format
     *
     * @param string: date in the string format
     * @return date
     *
     * @throws ParseException
     *
     */
    public static Date parseDateFromString(final String date) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd").parse(date);
        } catch (ParseException error) {
            return null;
        }
    }


    public static LocalDate addDays(LocalDate date, long daysToAdd){
        final LocalDate nextDate  =  date.plusDays(daysToAdd);
        return nextDate;
    }


}
