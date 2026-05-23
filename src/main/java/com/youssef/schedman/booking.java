package com.youssef.schedman;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class booking {
    private String studentName;
    private ZonedDateTime sTime;
    private ZonedDateTime eTime;

    private static final DateTimeFormatter icsFormatter = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss");

    public booking(List<LocalDateTime> new_booking_DateTimes, String studentName) {

        this.sTime = new_booking_DateTimes.get(0).atZone(ZoneId.of("America/New_York"));
        this.eTime = new_booking_DateTimes.get(1).atZone(ZoneId.of("America/New_York"));
        this.studentName = studentName;
        
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setSTime(ZonedDateTime sTime) {
        this.sTime = sTime;
    }

    public void setETime(ZonedDateTime eTime) {
        this.eTime = eTime;
    }

    @Override
    public String toString() {
        return String.format("Booking[student=%s, start time=%s, end time=%s]",
            studentName, sTime, eTime);
    }

    public ZonedDateTime getStart() {
        return sTime;
    }

    public ZonedDateTime getEnd() {
        return eTime;
    }

    public String getName() {
        return studentName;
    }

    public String ICS_Format () {
        StringBuilder sb = new StringBuilder();
        sb.append("BEGIN:VEVENT\n");
        sb.append("SUMMARY:").append(studentName).append("\n");
        sb.append("DTSTART;TZID=America/Toronto:").append(sTime.format(icsFormatter)).append("\n");
        sb.append("DTEND;TZID=America/Toronto:").append(eTime.format(icsFormatter)).append("\n");
        sb.append("DESCRIPTION:Scheduled session for ").append(studentName).append("\n");
        sb.append("END:VEVENT\n");
        return sb.toString();
    }
}
