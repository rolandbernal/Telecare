public class TestDB {
    public static void main(String[] args) {
        System.out.println("DB test starting...");
        try {
            DBHelper.init();
            java.util.List<UserAccount> users = DBHelper.loadAccounts();
            System.out.println("Loaded users count: " + users.size());
            for (int i = 0; i < Math.min(5, users.size()); i++) {
                UserAccount u = users.get(i);
                System.out.println((i+1) + ": " + u.email + " | status=" + u.status + " | date=" + u.date);
            }
            System.out.println("DB test finished.");
        } catch (Exception ex) {
            System.err.println("Test failed: " + ex);
            ex.printStackTrace();
        }
    }
}
