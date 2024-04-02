package com.intuit.fuzzymatcher.util.parsers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * This class provides methods to convert a text string into a Date object.
 */
public class DateParser {

    /**
     * This method converts a text string into a Date object using the format "yyyy-MM-dd".
     *
     * @param dateString the text string representing the date in "yyyy-MM-dd" format
     * @return the Date object corresponding to the text string, or null if the string could not be parsed
     */
    public Date textToDate(String dateString) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        try {
            return dateFormat.parse(dateString);
        } catch (ParseException e) {
            e.printStackTrace();
        }

        return null;
    }

}
