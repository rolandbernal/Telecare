import java.sql.*;
import java.util.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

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
        try (Connection c = getConnection()) {
            ensureUsersTable(c);
        } catch (Exception ex) {
            System.err.println("DB init failed: " + ex);
        }
    }

    private static void ensureUsersTable(Connection c) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS users ("
                + "id INT AUTO_INCREMENT PRIMARY KEY,"
                + "email VARCHAR(100) UNIQUE NOT NULL,"
                + "mobile VARCHAR(20),"
                + "password VARCHAR(255) NOT NULL,"
                + "name VARCHAR(100),"
                + "doctor VARCHAR(100),"
                + "appointment_type VARCHAR(100),"
                + "appointment_date VARCHAR(50),"
                + "appointment_time VARCHAR(50),"
                + "reason TEXT,"
                + "status VARCHAR(50)"
                + ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4";
        try (Statement s = c.createStatement()) {
            s.execute(sql);
        }

        Map<String, String> columns = getUsersColumns(c);
        if (columns.containsKey("password")) {
            try (Statement s = c.createStatement()) {
                s.execute("ALTER TABLE users MODIFY COLUMN `password` VARCHAR(255) NOT NULL");
            } catch (SQLException ex) {
                // Some database configurations restrict DDL; the application can still
                // use an existing sufficiently sized column.
            }
        }

        if (!columns.containsKey("appointment_time") && !columns.containsKey("time")) {
            try (Statement s = c.createStatement()) {
                s.execute("ALTER TABLE users ADD COLUMN appointment_time VARCHAR(50)");
            }
        }
    }

    private static Map<String, String> getUsersColumns(Connection c) throws SQLException {
        Map<String, String> columns = new HashMap<>();
        DatabaseMetaData metadata = c.getMetaData();
        try (ResultSet rs = metadata.getColumns(c.getCatalog(), null, "users", null)) {
            while (rs.next()) {
                String column = rs.getString("COLUMN_NAME");
                columns.put(column.toLowerCase(Locale.ROOT), column);
            }
        }
        return columns;
    }

    private static String getColumn(Map<String, String> columns, String... candidates) throws SQLException {
        for (String candidate : candidates) {
            String column = columns.get(candidate.toLowerCase(Locale.ROOT));
            if (column != null) return "`" + column + "`";
        }
        throw new SQLException("users table is missing expected column; checked " + Arrays.toString(candidates));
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
        try (Connection c = getConnection()) {
            ensureUsersTable(c);
            Map<String, String> columns = getUsersColumns(c);
            try (Statement s = c.createStatement()) {
            String q = "SELECT "
                    + getColumn(columns, "email") + " AS email, "
                    + getColumn(columns, "password") + " AS password, "
                    + getColumn(columns, "name", "patient_name") + " AS account_name, "
                    + getColumn(columns, "mobile", "patientMobile", "phone_mobile") + " AS account_mobile, "
                    + getColumn(columns, "doctor") + " AS doctor, "
                    + getColumn(columns, "type", "appointment_type") + " AS appointment_type, "
                    + getColumn(columns, "date", "appointment_date") + " AS appointment_date, "
                    + getColumn(columns, "time", "appointment_time") + " AS appointment_time, "
                    + getColumn(columns, "status") + " AS status, "
                    + getColumn(columns, "reason") + " AS reason FROM users";
            try (ResultSet rs = s.executeQuery(q)) {
                while (rs.next()) {
                    UserAccount u = new UserAccount();
                    u.email = rs.getString("email");
                    u.password = rs.getString("password");
                    u.name = rs.getString("account_name");
                    u.patientMobile = rs.getString("account_mobile");
                    u.doctor = rs.getString("doctor");
                    u.type = rs.getString("appointment_type");
                    u.date = rs.getString("appointment_date");
                    u.time = rs.getString("appointment_time");
                    u.status = rs.getString("status");
                    u.reason = rs.getString("reason");
                    list.add(u);
                }
            }
            }
        } catch (Exception ex) {
            System.err.println("loadAccounts failed: " + ex);
        }
        return list;
    }

    public static boolean verifyPassword(UserAccount account, String password) {
        if (account == null || password == null || account.password == null) return false;

        if (PasswordHasher.isHash(account.password)) {
            return PasswordHasher.verify(password, account.password);
        }

        // One-time migration for accounts created before password hashing existed.
        byte[] entered = password.getBytes(StandardCharsets.UTF_8);
        byte[] stored = account.password.getBytes(StandardCharsets.UTF_8);
        if (!MessageDigest.isEqual(entered, stored)) return false;

        String hashed = PasswordHasher.hash(password);
        try (Connection c = getConnection()) {
            ensureUsersTable(c);
            Map<String, String> columns = getUsersColumns(c);
            String sql = "UPDATE users SET " + getColumn(columns, "password") + "=?" +
                    " WHERE " + getColumn(columns, "email") + "=?";
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, hashed);
                ps.setString(2, account.email);
                ps.executeUpdate();
            }
            account.password = hashed;
            return true;
        } catch (Exception ex) {
            System.err.println("Password migration failed: " + ex);
            return false;
        }
    }

    public static void insertAccount(UserAccount u) {
        if (u == null || u.email == null || u.password == null) return;
        try (Connection c = getConnection()) {
            ensureUsersTable(c);
            Map<String, String> columns = getUsersColumns(c);
            String name = getColumn(columns, "name", "patient_name");
            String mobile = getColumn(columns, "mobile", "patientMobile", "phone_mobile");
            String type = getColumn(columns, "type", "appointment_type");
            String date = getColumn(columns, "date", "appointment_date");
            String time = getColumn(columns, "time", "appointment_time");
            String sql = "INSERT INTO users (" + getColumn(columns, "email") + "," + getColumn(columns, "password") + "," + name + "," + mobile + "," + getColumn(columns, "doctor") + "," + type + "," + date + "," + time + "," + getColumn(columns, "status") + "," + getColumn(columns, "reason") + ") VALUES (?,?,?,?,?,?,?,?,?,?) "
                    + "ON DUPLICATE KEY UPDATE " + getColumn(columns, "password") + "=VALUES(" + getColumn(columns, "password") + "), "
                    + name + "=VALUES(" + name + "), " + mobile + "=VALUES(" + mobile + "), "
                    + getColumn(columns, "doctor") + "=VALUES(" + getColumn(columns, "doctor") + "), "
                    + type + "=VALUES(" + type + "), " + date + "=VALUES(" + date + "), "
                    + time + "=VALUES(" + time + "), " + getColumn(columns, "status") + "=VALUES(" + getColumn(columns, "status") + "), "
                    + getColumn(columns, "reason") + "=VALUES(" + getColumn(columns, "reason") + ")";
            try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.email);
            ps.setString(2, PasswordHasher.isHash(u.password) ? u.password : PasswordHasher.hash(u.password));
            ps.setString(3, u.name);
            ps.setString(4, u.patientMobile);
            ps.setString(5, u.doctor);
            ps.setString(6, u.type);
            ps.setString(7, u.date);
            ps.setString(8, u.time);
            ps.setString(9, u.status);
            ps.setString(10, u.reason);
            ps.executeUpdate();
            }
        } catch (Exception ex) {
            System.err.println("insertAccount failed: " + ex);
        }
    }

    public static void updateAccount(UserAccount u) {
        if (u == null || u.email == null) return;
        try (Connection c = getConnection()) {
            ensureUsersTable(c);
            Map<String, String> columns = getUsersColumns(c);
            String sql = "UPDATE users SET " + getColumn(columns, "password") + "=?, "
                    + getColumn(columns, "name", "patient_name") + "=?, "
                    + getColumn(columns, "mobile", "patientMobile", "phone_mobile") + "=?, "
                    + getColumn(columns, "doctor") + "=?, "
                    + getColumn(columns, "type", "appointment_type") + "=?, "
                    + getColumn(columns, "date", "appointment_date") + "=?, "
                    + getColumn(columns, "time", "appointment_time") + "=?, "
                    + getColumn(columns, "status") + "=?, "
                    + getColumn(columns, "reason") + "=? WHERE " + getColumn(columns, "email") + "=?";
            try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, PasswordHasher.isHash(u.password) ? u.password : PasswordHasher.hash(u.password));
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
            }
        } catch (Exception ex) {
            System.err.println("updateAccount failed: " + ex);
        }
    }
}