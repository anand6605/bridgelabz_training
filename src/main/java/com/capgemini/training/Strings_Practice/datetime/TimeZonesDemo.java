package com.capgemini.training.builtin_functions.datetime;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Displays the current time in GMT, IST, and PST time zones using ZonedDateTime and ZoneId.
 *
 * @author Anand
 * @since 31-12-2026
 */
public class TimeZonesDemo {
    public static void displayTimeInZone(String label, String zoneId, DateTimeFormatter formatter) {
        ZonedDateTime currentTime = ZonedDateTime.now(ZoneId.of(zoneId));
        System.out.println(label + " (" + zoneId + "): " + currentTime.format(formatter));
    }

    public static void main(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss z");

        displayTimeInZone("GMT", "GMT", formatter);
        displayTimeInZone("IST", "Asia/Kolkata", formatter);
        displayTimeInZone("PST", "America/Los_Angeles", formatter);
    }
}
