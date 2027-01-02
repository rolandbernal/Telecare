public class TestDBInsert {
    public static void main(String[] args) {
        try {
            System.out.println("TestDBInsert: starting");
            UserAccount u = new UserAccount();
            String now = java.time.Instant.now().toString().replace(':','-');
            u.email = "testuser_" + now + "@example.com";
            u.password = PasswordHasher.hash("pw" + now);
            u.name = "Test User";
            u.patientMobile = "0900123456";
            u.doctor = "Andrei Tecson";
            u.type = "Online Consultation";
            u.date = "05/23/2026 — 10:00 AM";
            u.time = "10:00";
            u.status = "Pending";
            u.reason = "Automated test insert";

            DBHelper.insertAccount(u);
            System.out.println("Inserted test user: " + u.email);

            java.util.List<UserAccount> users = DBHelper.loadAccounts();
            System.out.println("Total users after insert: " + users.size());
            boolean found = users.stream().anyMatch(x -> x.email != null && x.email.equals(u.email));
            System.out.println("Inserted user found: " + found);

            System.out.println("TestDBInsert: finished");
        } catch (Throwable t) {
            System.err.println("Test failed: " + t);
            t.printStackTrace();
        }
    }
}
