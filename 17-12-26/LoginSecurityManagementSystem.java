class LoginSecurityManagementSystem {
    String username;
    String password;
    int attempts = 0;
    boolean locked = false;

    static int maxAttempts;

    static {
        maxAttempts = 3;
        System.out.println("Security Policy Loaded");
        System.out.println("Maximum Login Attempts: " + maxAttempts);
    }

    LoginSecurityManagementSystem(String user, String pass) {
        username = user;
        password = pass;
    }

    void login(String enteredPassword) {
        if (locked) {
            System.out.println(username + " account is locked");
            return;
        }

        if (canLogin(this)) {
            if (password.equals(enteredPassword)) {
                System.out.println(username + " login successful");
                attempts = 0;
            } else {
                attempts++;
                System.out.println("Incorrect password for " + username);

                if (attempts >= maxAttempts) {
                    locked = true;
                    System.out.println(username + " account is locked");
                }
            }
        }
    }

    static boolean canLogin(LoginSecurityManagementSystem user) {
        return !user.locked && user.attempts < maxAttempts;
    }

    public static void main(String[] args) {
        LoginSecurityManagementSystem u1 =
            new LoginSecurityManagementSystem("Arun", "1234");
        LoginSecurityManagementSystem u2 =
            new LoginSecurityManagementSystem("Bala", "5678");
        LoginSecurityManagementSystem u3 =
            new LoginSecurityManagementSystem("Divya", "abcd");

        // Successful login
        u1.login("1234");

        // Incorrect password and account locking
        u2.login("wrong1");
        u2.login("wrong2");
        u2.login("wrong3");
        u2.login("5678");

        // Another user's login
        u3.login("wrong");
        u3.login("abcd");
    }
}