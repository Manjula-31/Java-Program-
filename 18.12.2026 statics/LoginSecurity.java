
class User {

    String username;
    int attempts;
    boolean locked;

    static final int MAX_ATTEMPTS = 3;

    // Initial security policy
    static {
        System.out.println("Security Policy Loaded");
        System.out.println("Maximum Attempts: " + MAX_ATTEMPTS);
    }

    User(String username) {
        this.username = username;
        this.attempts = 0;
        this.locked = false;
    }

    static boolean canLogin(User u) {
        return !u.locked && u.attempts < MAX_ATTEMPTS;
    }

    void login(String password) {

        if (!canLogin(this)) {
            System.out.println(username + " Account Locked");
            return;
        }

        if (password.equals("1234")) {
            System.out.println(username + " Login Successful");
            attempts = 0;
        } else {
            attempts++;

            System.out.println(username +
                    " Incorrect Password. Attempts: " + attempts);

            if (attempts == MAX_ATTEMPTS) {
                locked = true;
                System.out.println(username + " Account Locked");
            }
        }
    }
}

public class LoginSecurity {
    public static void main(String[] args) {

        User u1 = new User("Arun");
        User u2 = new User("Priya");
        User u3 = new User("Kumar");

        // Successful login
        u1.login("1234");

        // Incorrect passwords
        u2.login("1111");
        u2.login("2222");
        u2.login("3333");

        // Locked user tries again
        u2.login("1234");

        // Another user
        u3.login("1234");
        u3.login("9999");

        System.out.println("Arun Can Login: " +
                User.canLogin(u1));

        System.out.println("Priya Can Login: " +
                User.canLogin(u2));

        System.out.println("Kumar Can Login: " +
                User.canLogin(u3));
    }
}
