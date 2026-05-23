package com.youssef.schedman;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoField;


public class schedParser {

    
   public static List<booking> getBookings(List<List<Object>> sheetsOutput, LocalDate DATE){

      List<booking> out = new ArrayList<>();
      List<LocalDateTime> current_booking_date = new ArrayList<>();
      String studentName = null;
      
      
      for (int i = 0; i < sheetsOutput.size(); i++) {
         if (sheetsOutput.get(i) == null) continue;
         
         for (int j = 0; j < sheetsOutput.get(i).size(); j+=2){
            String timeCell = (String) sheetsOutput.get(i).get(j);
            String nameCell = (String) sheetsOutput.get(i).get(j + 1);

            if ((timeCell == null || nameCell == null) || (timeCell.isBlank() || nameCell.isBlank())) continue;

            try { 
               current_booking_date.addAll(parse_time(timeCell, DATE.plusDays(j/2))); //Add Time
               studentName = parseName(nameCell); //Add Name
            } catch (Exception e) {
               System.err.printf("Error at index (%d, %d) \n%s", i ,j, e.getMessage());
               continue;
            }

            System.out.printf("Index: %d, %d | Date: %s | Time: %s - %s \n Index: %d, %d | Name: %s \n\n", 
               i, 
               j,
               current_booking_date.get(0).toLocalDate().toString(), 
               current_booking_date.get(0).toLocalTime().toString(),
               current_booking_date.get(1).toLocalTime().toString(),
               i,
               j + 1,
               studentName);

            out.add(new booking(current_booking_date, studentName));
            current_booking_date.clear();
            
         }

      } 
   
      return out;
   }

   private static List<LocalDateTime> parse_time (String time, LocalDate DATE) throws Exception{

      List<LocalDateTime> out = new ArrayList<>();

      try { 
         LocalTime sTime = LocalTime.parse(time_helper(time.substring(0,time.indexOf('-')).trim()));
         out.add(LocalDateTime.of(DATE, sTime));
      } catch (Exception e) {
         throw e;
      } 

      try {LocalTime eTime = LocalTime.parse(time_helper(time.substring(time.indexOf('-') + 1).trim()));
      out.add(LocalDateTime.of(DATE, eTime));
      } catch (Exception e) {
         throw e;
      }

      return out;
   }

   private static String time_helper (String time) {
      String Hour = Integer.valueOf(time.substring(0,time.indexOf(':'))) > 9 
         ? time.substring(0,time.indexOf(':')) 
         : String.valueOf(Integer.valueOf(time.substring(0,time.indexOf(':'))) + 12) ;
      String Min = time.substring(time.indexOf(':'));

      return (Hour.concat(Min));
   }

   private static String parseName (String cell) throws Exception{

      try {
         String stuName = cell.substring(0, cell.indexOf('/')).trim().toLowerCase();
         stuName = capitalize(stuName);

         String parName = cell.substring(cell.indexOf('/') + 1).trim().toLowerCase();
         parName = parName.substring(0, getFirstNonAlphanumeric(parName));
         parName = capitalize(parName);

         return stuName + "/" + parName;

      } catch (Exception e) {
         throw e;
      }
   }

   private static int getFirstNonAlphanumeric(String cell) {
      
      if (cell == null) return -1;

      for (char c : cell.toCharArray()) {
         if (!Character.isLetterOrDigit(c)) return cell.indexOf(c);
      }
      
      return (cell.length() - 1);
   }

   public static LocalDate getDate (String sheetTitle) {

      String startDate = sheetTitle.substring(0, sheetTitle.indexOf('-')).trim();
      DateTimeFormatter formatter = new DateTimeFormatterBuilder()
         .appendPattern("MMM d")
         .parseDefaulting(ChronoField.YEAR, 2026)
         .toFormatter(Locale.ENGLISH);
   
      try {
         return LocalDate.parse(startDate, formatter);
      } catch (DateTimeParseException e) {
         System.err.println("Parsing Error:" + e.getMessage());
         return LocalDate.MAX;
      }
   }

   private static String capitalize (String name) {
      if (name == null || name.isEmpty()) return null;
      return name.substring(0,1).toUpperCase() + name.substring(1);
   }
}
