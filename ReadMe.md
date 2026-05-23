# Schedule Parser

Built to automate the admin side of my tutoring job so I can focus on university.

Every week my employer publishes a schedule in Google Sheets. This tool fetches that sheet, parses the bookings, and syncs them to my calendar automatically.

Written with human hands. 

## What it does

- Connects to Google Sheets via a service account
- Parses weekly schedule into structured booking objects
- Creates calendar events automatically
- Runs on a fixed interval, detecting changes between polls

## Stack

- Java
- Google Sheets API v4
- Google Calendar API
- Docker

## Future Features

- **Distinguish recurring vs cover classes** — treat one-off cover sessions differently from regular students
- **Trigger on sheet change** — replace polling with push notifications from the Sheets API
- **Timesheet generation** — automatically compile and export a timesheet to send to my employer
- **Student notes integration** — maintain per-student notes and surface them alongside calendar events