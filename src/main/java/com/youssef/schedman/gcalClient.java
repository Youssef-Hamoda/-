package com.youssef.schedman;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.client.util.store.FileDataStoreFactory;
import com.google.api.client.util.DateTime;
import com.google.api.services.calendar.Calendar;
import com.google.api.services.calendar.CalendarScopes;
import com.google.api.services.calendar.Calendar.CalendarList;
import com.google.api.services.calendar.model.Event;
import com.google.api.services.calendar.model.EventDateTime;
import com.google.api.services.calendar.model.Events;
import com.google.api.client.http.javanet.NetHttpTransport;

public class gcalClient {

    private static final String APPNAME = "Calendar Manager";
    private static final GsonFactory JSON_FACTORY = GsonFactory.getDefaultInstance();
    private static final String TUTORING_CAL = "5087908dbbbf12359281eb34d4c5bf38ea415c58375987e038271b2f41e07ab1@group.calendar.google.com";

    public static Calendar getCalendarService() throws IOException, GeneralSecurityException {
        //load credentials

        FileInputStream credentialStream = new FileInputStream("resources\\calendarClient.json");
        GoogleCredentials credentials = GoogleCredentials.fromStream(credentialStream)
            .createScoped(Collections.singleton(CalendarScopes.CALENDAR));

        return new Calendar.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                JSON_FACTORY,
                new HttpCredentialsAdapter(credentials))
            .setApplicationName(APPNAME)
            .build();
    }

    public static Event createEvent(booking Booking, Calendar service) {
        DateTimeFormatter googleFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssXXX");

        DateTime sTime = new DateTime(Booking.getStart().format(googleFormatter));
        DateTime eTime = new DateTime(Booking.getEnd().format(googleFormatter));

        EventDateTime start = new EventDateTime()
            .setDateTime(sTime)
            .setTimeZone("America/Toronto");
        EventDateTime end = new EventDateTime()
            .setDateTime(eTime)
            .setTimeZone("America/Toronto");

        Event event = new Event()
            .setSummary(Booking.getName())
            .setStart(start)
            .setEnd(end)
            .setDescription("Booking created on" + LocalDate.now());

        try {
            event = service.events().insert(TUTORING_CAL, event).execute();
            System.out.printf("Event created: %s\n", event.getHtmlLink());
            return event;

        } catch (IOException e) {
            System.err.println("IO Exception: " + e.getMessage());
            return null;
        }
    }
    
    public static List<Event> createEvents (List<booking> Bookings) {
        
        try {
            Calendar service = getCalendarService();
            List<Event> out = new ArrayList<>();

            for (booking Booking : Bookings) {
                out.add(createEvent(Booking, service));
            }

            return out;

        } catch (IOException e) {
            System.err.println("Calendar Service IO Exception: " + e.getMessage());
            return null;

        } catch (GeneralSecurityException e) {
            System.err.println("Calendar Service General Security Exception: " + e.getMessage());
            return null;
        }
    }

    public static com.google.api.services.calendar.model.Calendar getCalendar() {
        //use client to fetch calendars
        //used implementation from Google dev docs 
        
        try {   
            Calendar service = getCalendarService();
            com.google.api.services.calendar.model.Calendar result = service.calendars().get(TUTORING_CAL).execute();
            System.out.println("Calendars retrieved.%n" + result.toPrettyString());
            

            return result;

        } catch (GeneralSecurityException e) {
            System.err.println("Security/Transport Error: " + e.getMessage());
            return null;
    
        } catch (IOException e) {
            System.err.println("IO Exception: " + e.getMessage());
            return null;
        } catch (Exception e) {
            System.err.println("Other Exception: " + e.getMessage());
            return null;
        }
    
        
    }

    // public static String getTitle(String sheetID) {
    //     try {   
    //         Sheets service = getSheetsService();
    //         Spreadsheet result = service.spreadsheets().get(sheetID).execute();
    //         List<Sheet> vals = result.getSheets();

    //         if (vals == null || vals.isEmpty()) {
    //             System.out.println("No data found.");
    //         } else {
    //             System.out.printf("%d rows retrieved.%n", vals.size());
    //         }

    //         return vals.getFirst().getProperties().getTitle();

    //     } catch (GoogleJsonResponseException e) {
    //         System.err.println("Google API Error: " + e.getDetails().getMessage());
    //         return null;
        

    //     } catch (GeneralSecurityException e) {
    //         System.err.println("Security/Transport Error: " + e.getMessage());
    //         return null;
    
    //     } catch (IOException e) {
    //         System.err.println("IO Exception: " + e.getMessage());
    //         return null;
    //     }
    // }

}