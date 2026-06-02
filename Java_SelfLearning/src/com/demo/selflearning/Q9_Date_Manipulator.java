package com.demo.selflearning;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Q9_Date_Manipulator {

    public static LocalDate stringToDate(String dateStr) {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return LocalDate.parse(dateStr, formatter);
    }

   
    public static String dateToString(LocalDate date) {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return date.format(formatter);
    }

    
    public static long daysBetween(LocalDate d1, LocalDate d2) {
        return ChronoUnit.DAYS.between(d1, d2);
    }

    public static void main(String[] args) {

        
        String dateStr = "15-01-2020";
        LocalDate date = stringToDate(dateStr);
        System.out.println("String to Date: " + date);

       
        String convertedString = dateToString(date);
        System.out.println("Date to String: " + convertedString);

        
        LocalDate date1 = LocalDate.of(2020, 1, 15);
        LocalDate date2 = LocalDate.of(2020, 2, 28);

        long days = daysBetween(date1, date2);
        System.out.println("Days Between Dates: " + days);
    }
}
