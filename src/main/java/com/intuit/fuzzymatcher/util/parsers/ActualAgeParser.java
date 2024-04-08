package com.intuit.fuzzymatcher.util.parsers;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;

public class ActualAgeParser {
    public int getActualAge (Date age) {
        
        LocalDate birthLocalDate = age.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate currentDate = LocalDate.now();
        Period period = Period.between(birthLocalDate, currentDate);
        int actualAge = period.getYears();
        return actualAge;
    }
}
