package admin;

public class AdminInformations {
    private final String username = "admin";
    private final String password = "admin123";

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

   public void login() {
        if (authenticate(username, password)) {
            System.out.println("Login successful. Welcome, " + username + "!");
        } else {
            System.out.println("Login failed. Please check your credentials.");
        }
    }

    public boolean authenticate(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }
}
