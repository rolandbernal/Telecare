import java.sql.*;
import java.util.*;
import java.io.*;

// Simple DB helper for MySQL. Reads connection info from db.properties (optional).
// Place db.properties next to the compiled classes or project root. Defaults are provided.
public class DBHelper {
    private static String url;
    private static String user;
    private static String password;

    static {
        // load defaults
        String host = "localhost";
        String port = "3306";
        String database = "telecare";
        user = "root";
        password = "";

        // try to load db.properties
        Properties p = new Properties();
        // Look in several likely locations so running from src or project root works:
        File[] candidates = new File[] {
            new File("db.properties"),            // working directory
            new File(".." + File.separator + "db.properties") // parent (project root when running from src)
        };

        boolean loaded = false;
        for (File f : candidates) {
            if (f.exists() && f.isFile()) {
                try (FileInputStream fis = new FileInputStream(f)) {
                    p.load(fis);
                    host = p.getProperty("db.host", host);
                    port = p.getProperty("db.port", port);
                    // support both db.database and db.name (some configs use db.name)
                    database = p.getProperty("db.database", p.getProperty("db.name", database));
                    user = p.getProperty("db.user", user);
                    // support both db.password and db.pass
                    password = p.getProperty("db.password", p.getProperty("db.pass", password));
                    System.out.println("DBHelper: loaded configuration from " + f.getAbsolutePath());
                    loaded = true;
                    break;
                } catch (Exception ex) {
                    System.err.println("Failed to read db.properties: " + ex);
                }
            }
        }

        // If not loaded from file, try loading resource from classpath
        if (!loaded) {
            try (InputStream is = DBHelper.class.getResourceAsStream("/db.properties")) {
                if (is != null) {
                    p.load(is);
                    host = p.getProperty("db.host", host);
                    port = p.getProperty("db.port", port);
                    database = p.getProperty("db.database", p.getProperty("db.name", database));
                    user = p.getProperty("db.user", user);
                    password = p.getProperty("db.password", p.getProperty("db.pass", password));
                    System.out.println("DBHelper: loaded configuration from classpath resource db.properties");
                    loaded = true;
                }
            } catch (Exception ex) {
                // ignore
            }
        }

        // include allowPublicKeyRetrieval to support common MySQL auth setups; keep useSSL=false by default
        url = String.format("jdbc:mysql://%s:%s/%s?serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true", host, port, database);
        System.out.println("DBHelper: connecting to jdbc url for db=" + database + " at " + host + ":" + port + " user=" + user);
    }

    public static void init() {
        try (Connection c = getConnection(); Statement s = c.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS users ("
                    + "email VARCHAR(255) PRIMARY KEY,"
                    + "password VARCHAR(255),"
                    + "name VARCHAR(255),"
                    + "patientMobile VARCHAR(50),"
                    + "doctor VARCHAR(255),"
                    + "type VARCHAR(255),"
                    + "date VARCHAR(255),"
                    + "time VARCHAR(255),"
                    + "status VARCHAR(50),"
                    + "reason TEXT"
                    + ")";
            s.execute(sql);
        } catch (Exception ex) {
            System.err.println("DB init failed: " + ex);
        }
    }

    private static Connection getConnection() throws SQLException, ClassNotFoundException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            // older driver name fallback
            try { Class.forName("com.mysql.jdbc.Driver"); } catch (ClassNotFoundException ex) {}
        }
        return DriverManager.getConnection(url, user, password);
    }

    public static java.util.List<UserAccount> loadAccounts() {
        java.util.List<UserAccount> list = new ArrayList<>();
        try (Connection c = getConnection(); Statement s = c.createStatement()) {
            String q = "SELECT email, password, name, patientMobile, doctor, type, date, time, status, reason FROM users";
            try (ResultSet rs = s.executeQuery(q)) {
                while (rs.next()) {
                    UserAccount u = new UserAccount();
                    u.email = rs.getString("email");
                    u.password = rs.getString("password");
                    u.name = rs.getString("name");
                    u.patientMobile = rs.getString("patientMobile");
                    u.doctor = rs.getString("doctor");
                    u.type = rs.getString("type");
                    u.date = rs.getString("date");
                    u.time = rs.getString("time");
                    u.status = rs.getString("status");
                    u.reason = rs.getString("reason");
                    list.add(u);
                }
            }
        } catch (Exception ex) {
            System.err.println("loadAccounts failed: " + ex);
        }
        return list;
    }

    public static void insertAccount(UserAccount u) {
        if (u == null || u.email == null) return;
        String sql = "INSERT INTO users (email,password,name,patientMobile,doctor,type,date,time,status,reason) VALUES (?,?,?,?,?,?,?,?,?,?) "
                + "ON DUPLICATE KEY UPDATE password=VALUES(password), name=VALUES(name), patientMobile=VALUES(patientMobile)";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.email);
            ps.setString(2, u.password);
            ps.setString(3, u.name);
            ps.setString(4, u.patientMobile);
            ps.setString(5, u.doctor);
            ps.setString(6, u.type);
            ps.setString(7, u.date);
            ps.setString(8, u.time);
            ps.setString(9, u.status);
            ps.setString(10, u.reason);
            ps.executeUpdate();
        } catch (Exception ex) {
            System.err.println("insertAccount failed: " + ex);
        }
    }

    public static void updateAccount(UserAccount u) {
        if (u == null || u.email == null) return;
        String sql = "UPDATE users SET password=?, name=?, patientMobile=?, doctor=?, type=?, date=?, time=?, status=?, reason=? WHERE email=?";
        try (Connection c = getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.password);
            ps.setString(2, u.name);
            ps.setString(3, u.patientMobile);
            ps.setString(4, u.doctor);
            ps.setString(5, u.type);
            ps.setString(6, u.date);
            ps.setString(7, u.time);
            ps.setString(8, u.status);
            ps.setString(9, u.reason);
            ps.setString(10, u.email);
            int updated = ps.executeUpdate();
            if (updated == 0) {
                // if no row updated, insert new
                insertAccount(u);
            }
        } catch (Exception ex) {
            System.err.println("updateAccount failed: " + ex);
        }
    }
}