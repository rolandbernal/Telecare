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
- MySQL Connector/J
- JCalendar
- The included image and asset files

### Database Setup

Create the database in MySQL:

```sql
CREATE DATABASE telecare;
```

Configure `db.properties` in the project root if MySQL does not use the default settings:

```properties
db.host=localhost
db.port=3306
db.name=telecare
db.user=root
db.pass=
```

The Java app loads the database configuration at startup and creates the required `users` table automatically.

### Run

Linux or macOS:

```bash
cd src
javac -cp ".:../mysql-connector-j-9.7.0.jar:../lib/jcalendar-1.4/lib/*" *.java
java -cp ".:../mysql-connector-j-9.7.0.jar:../lib/jcalendar-1.4/lib/*" Sys
```

Windows Command Prompt:

```bat
cd src
javac -cp ".;..\mysql-connector-j-9.7.0.jar;..\lib\jcalendar-1.4\lib\*" *.java
java -cp ".;..\mysql-connector-j-9.7.0.jar;..\lib\jcalendar-1.4\lib\*" Sys
```

Run the app from the project root or `src` directory so the relative image assets and `db.properties` can be found.

## C# WinForms Demo

The converted application demonstrates the patient, doctor, and admin interfaces without database persistence.

### Requirements

- .NET 8 or newer
- Windows

```bash
cd src/OOPConverted
dotnet run
```

The demo is intended as a local interface prototype. It does not persist data between runs.

## Limitations

- No live video, voice, or chat teleconsultation
- Basic medical records only; no full EMR, laboratory, prescription, diagnostic image, or billing support
- Requires a stable internet connection for database-backed use
- Record accuracy depends on user-entered information
