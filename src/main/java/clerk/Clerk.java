package clerk;

import book.ControllerBooks;

public class Clerk {
    private String name;
    private String email;
    private String password;
    private String dateRegistered;
    private ControllerBooks bookController;

    public Clerk(String username, String email, String password, String dateRegistered) {
        this.name = username;
        this.email = email;
        this.password = password;
        this.dateRegistered = dateRegistered;
        this.bookController = new ControllerBooks();
    }

    // Getters and setters for the fields

    public String getName() {
        return name;
    }

    public void setName(String username) {
        this.name = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getDateRegistered() {
        return dateRegistered;
    }

    public void setDateRegistered(String dateRegistered) {
        this.dateRegistered = dateRegistered;
    }

}
