# TeleCare+

TeleCare+ is a desktop digital appointment system that helps patients schedule consultations, doctors review appointment requests, and administrators monitor system activity. It was developed as a system proposal for STI College Caloocan.

## Features

- Patient account registration and login
- Appointment booking, cancellation, and status tracking
- Doctor login and appointment review
- Admin dashboard for viewing users and appointment activity
- Patient consultation history and basic medical/appointment details
- MySQL persistence for the Java implementation

## Roles

| Role | Main actions |
| --- | --- |
| Patient | Create an account, book or cancel appointments, and view appointment information |
| Doctor | Sign in, review patient requests, and approve or decline appointments |
| Admin | Sign in and monitor registered users and appointment activity |

## Technology

- Java Swing
- MySQL and JDBC
- JCalendar
- C# WinForms (.NET) converted demo

## Project Structure

- `src/Sys.java` - main Java Swing application
- `src/DBHelper.java` - MySQL connection and account persistence
- `src/create_database.sql` - sample SQL reference
- `src/OOPConverted/` - C# WinForms version
- `*.png` - application interface and background assets
- `lib/jcalendar-1.4/` - JCalendar library
- `mysql-connector-j-9.7.0.jar` - MySQL JDBC driver

## Java Application

### Requirements

- Java JDK
- MySQL Server
- MySQL Connector/J, JCalendar, and the asset files already included in this repository

### Database Setup

Create the database in MySQL:

```sql
CREATE DATABASE telecare;
