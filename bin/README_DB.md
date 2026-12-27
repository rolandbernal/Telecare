Setup notes: Connecting this project to MySQL (Windows)

1) Install MySQL Server (you said you already did).
2) Add MySQL Connector/J (JDBC driver) to the project's classpath.
   - Download the driver (mysql-connector-java-*.jar) from https://dev.mysql.com/downloads/connector/j/
   - Copy the JAR into a folder named `lib` next to `src` (e.g. `C:\Users\Ryan Gosling\eclipse-workspace\OOP\lib\mysql-connector-java-8.0.xx.jar`).

3) (Optional) The UI uses JCalendar (com.toedter.calendar). If you don't have it, download jcalendar or jcalendar.jar and add it to `lib/` as well.
   - Or remove/replace the date chooser code in `Sys.java`.

4) Database credentials
   - DBHelper uses host=localhost, port=3306, database=telecare, user=root, password="" by default.
   - If your MySQL uses a different root password or a different user, edit `DBHelper.java` and update USER and PASS constants.

5) Create DB and tables
   - You can run the provided `create_database.sql` using MySQL Workbench or the mysql CLI, or simply let DBHelper create them automatically when the app starts.

6) Compile (Windows cmd.exe examples)

   cd "c:\Users\Ryan Gosling\eclipse-workspace\OOP\src"
   javac -cp ".;..\\lib\\*" Sys.java DBHelper.java

7) Run

   java -cp ".;..\\lib\\*" Sys

Notes & troubleshooting
- If you see ClassNotFoundException for com.mysql.cj.jdbc.Driver, ensure the Connector/J jar is on the classpath.
- If you see errors for com.toedter.calendar.JDateChooser, either add the jcalendar jar to lib or remove JDateChooser usage from the UI.
- DBHelper prints errors to stderr if DB connection fails; the app will still run using in-memory storage.
