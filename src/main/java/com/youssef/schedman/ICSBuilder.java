package com.youssef.schedman;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class ICSBuilder {

    /**
     * Iterates through a list of bookings and writes them to an .ics file.
     * @param bookings List of booking objects from your sheet parser.
     * @param fileName The destination path (e.g., "schedule.ics").
     */

    private static final String PATH = "files/";
    
    public static void generateICSFile(List<booking> bookings, String fileName) {
        StringBuilder icsContent = new StringBuilder();

        // ics header
        icsContent.append("BEGIN:VCALENDAR\n");
        icsContent.append("VERSION:2.0\n");
        icsContent.append("PRODID:-//Schedman//Booking System//EN\n");
        icsContent.append("CALSCALE:GREGORIAN\n");
        icsContent.append("METHOD:PUBLISH\n");

        // iterate and add events
        for (booking b : bookings) {
            icsContent.append(b.ICS_Format());
        }

        // add ics footer
        icsContent.append("END:VCALENDAR");

        // write to file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(PATH + fileName))) {
            writer.write(icsContent.toString());
            System.out.println("Successfully created: " + fileName);
        } catch (IOException e) {
            System.err.println("Error writing ICS file: " + e.getMessage());
        }
    }
}