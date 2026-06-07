package admin;

import book.Book;
import book.ControllerBooks;
import clerk.Clerk;
import clerk.ClerkController;

public class Admin {

    private ControllerBooks bookController;
    public ClerkController clerkController;

    public Admin(ControllerBooks bookController, ClerkController clerkController) {
        this.bookController = bookController;
        this.clerkController = clerkController;
    }

    public boolean login(String username, String password) {

        AdminInformations adminInfo = new AdminInformations();
        if (adminInfo.authenticate(username, password)) {
            System.out.println("Login successful. Welcome, " + username + "!");
            return true;
        } else {
            System.out.println("Login failed. Please check your credentials.");

            return false;
        }
    }

    public void addBookToLibrary(String title, String author, int publicationYear) {
        Book newBook = new Book(title, author, publicationYear);
        bookController.addBook(newBook);
    }

    public void removeBookFromLibrary(Book book) {
        bookController.removeBook(book);
    }

    public void addClerk(String name, String email, String password, String dateRegistered) {
        Clerk newClerk = new Clerk(name, email, password, dateRegistered);
        clerkController.addClerk(newClerk);
    }

    public void removeClerk(Clerk clerk) {
        clerkController.removeClerk(clerk);
    }

    public void checkClerks() {
        clerkController.checkClerkList();
    }

}
