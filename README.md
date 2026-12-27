# TeleCare+

TeleCare+ is a desktop digital appointment system that helps patients schedule consultations, doctors review appointment requests, and administrators monitor system activity. It was developed as a system proposal for STI College Caloocan.

## Features

- Patient account registration and login
- Appointment booking, cancellation, and status tracking
- Doctor login and appointment review
- Admin dashboard for viewing users and appointment activity
- Patient consultation history and basic medical/appointment details
- MySQL persistence for the Java implementation

# Main Screen
<img width="1366" height="746" alt="image" src="https://github.com/user-attachments/assets/fa81343c-590c-4d87-ad8d-2c928c07302d" />

# Login Form / Screen
<img width="1366" height="745" alt="image" src="https://github.com/user-attachments/assets/f8dddc30-3ad9-44d7-aa4e-a5a5431d971d" />

# Patient Registration
<img width="1366" height="747" alt="image" src="https://github.com/user-attachments/assets/7e01891b-0df6-4aa4-bf0d-5f23c48aa085" />

# Dashboard
<img width="1366" height="743" alt="image" src="https://github.com/user-attachments/assets/e6c82ed2-ebb1-4a2e-8ae6-8d316a8d57f8" />

# Book Appointmnt
<img width="1366" height="747" alt="image" src="https://github.com/user-attachments/assets/628fb287-e2ae-4d35-90b0-7f5ac32132b2" />

# Doctor Login Form / Screen
<img width="1366" height="745" alt="image" src="https://github.com/user-attachments/assets/71f1027d-a284-4537-a1f0-44ddb96fd32d" />

# Doctor Dashboard
<img width="1366" height="744" alt="image" src="https://github.com/user-attachments/assets/eacd5a0d-37fa-44f1-8928-c1cd867ac4a0" />

# Admin Dashboard
<img width="1365" height="742" alt="image" src="https://github.com/user-attachments/assets/124857dc-408c-4192-bdd8-9e24b431ea1d" />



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
