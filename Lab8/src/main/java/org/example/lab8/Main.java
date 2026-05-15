package org.example.lab8;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Main {
    static void main() {

        //current data
        LocalDate date = LocalDate.now();
        System.out.println(date);

        //current time
        LocalTime time = LocalTime.now();
        System.out.println(time);

        //current data and time
        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println(dateTime);

        //current data and time formate
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss:ns");
        String dateTimeFormate = dateTime.format(dateTimeFormatter);
        System.out.println(dateTimeFormate);
    }
}
