package com.youssef.schedman;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import com.google.api.services.calendar.model.Calendar;
import com.google.api.services.sheets.v4.model.Sheet;

/**
 * Unit test for simple App.
 */
public class AppTest 
{
    public static final String id = "14php-R_WjVcSaIePBr1Xugk0aq1bMiqA7LF5tPDVdps";
    public static final String range = "B4:O9";

    public static void main(String[] args) throws IOException, GeneralSecurityException
    {
        Main.main(null);   
    }

    public static void getValsTest () {
        

        List<List<Object>> test = sheetsClient.getValues(id, range);
        
        if (test != null) {
            System.out.println(test.toString());
            System.out.println(test.getClass());
            System.out.println(test.get(1).getClass());
            System.out.println(test.get(1).get(0).getClass());
        }
    }

    public static void getSheetsTest () {
        //List<Sheet> test = sheetsClient.getTitle(id);
        //for (Sheet sheet : test) {
            
            //String title = sheet.getProperties().getTitle();
            //Integer id = sheet.getProperties().getSheetId();
            //System.out.println(title + " (ID: " + id + ")");

        
    }

    public static void schedParserTest() {

        List<List<Object>> test = sheetsClient.getValues(id, range);
        String sheetTitle = sheetsClient.getTitle(id);
        LocalDate date = schedParser.getDate(sheetTitle);
        
        List<booking> classes= schedParser.getBookings(test, date);

        String fileName = "bookings_output.txt";
        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("--- BOOKING REPORT ---\n");
            writer.write("Generated on: " + LocalDateTime.now() + "\n\n");

            for (booking b : classes) {
                String entry = String.format("Student: %-15s | Date: %s | Start: %s | End: %s\n", 
                                b.getName(), 
                                b.getStart().toLocalDate().toString(),
                                b.getStart().toLocalTime().toString(), 
                                b.getEnd().toLocalTime().toString());
                
                writer.write(entry);
                System.out.print("Logged: " + entry); // Also print to console for verification
            }
            
            System.out.println("\nSuccess: Data written to " + fileName);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }

    public static void dateParserTest() {
        String test = sheetsClient.getTitle(id);
        System.out.println(schedParser.getDate(test).toString());
    }
}
