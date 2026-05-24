package com.youssef.schedman;
import java.time.LocalDate;
import java.util.List;
import com.google.api.services.calendar.model.Event;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {

    public static final String id = "14php-R_WjVcSaIePBr1Xugk0aq1bMiqA7LF5tPDVdps";
    public static final String range = "B4:O9";

    public static void main (String[] args) {

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        ChangeDetecor detector = new ChangeDetecor();

        scheduler.scheduleAtFixedRate(() -> {
            try {
                List<List<Object>> cells = sheetsClient.getValues(id, range);
                if (detector.hasChanged(cells)) {
                    System.out.println("Change found, adding");
                    String sheetTitle = sheetsClient.getTitle(id);

                    //call sched parser
                    LocalDate date = schedParser.getDate(sheetTitle);
                    List<booking> classes = schedParser.getBookings(cells, date);
                    
                    //add events
                    List<Event> events =  gcalClient.createEvents(classes);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }, 0, 1, TimeUnit.MINUTES);
    }   
}
    
    
    
