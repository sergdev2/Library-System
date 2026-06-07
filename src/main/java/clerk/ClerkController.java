package clerk;

import java.util.ArrayList;
import java.util.List;

import book.Book;
import book.ControllerBooks;

public class ClerkController {

    private List<Clerk> clerks;
    private ControllerBooks bookController;

    public ClerkController() {
        this.clerks = new ArrayList<>();
    }

    public void addClerk(Clerk clerk) {
        clerks.add(clerk);
    }

    public void removeClerk(Clerk clerk) {
        clerks.remove(clerk);
    }

    public List<Clerk> getClerks() {
        return clerks;
    }

    public void checkClerkList() {
        if (clerks.isEmpty()) {
            System.out.println("No clerks available.");
        } else {
            System.out.println("Clerks:");
            for (Clerk clerk : clerks) {
                System.out.println(clerk.getName());
            }
        }
    }

    public Clerk getClerksByUsername(List<Clerk> clerks, String username) {
        for (Clerk clerk : clerks) {
            if (clerk.getName().equals(username)) {
                return clerk;
            }else {
                System.out.println("Clerk with username " + username + " not found or was not registered.");
            }
        }
        return null; // Return null if no clerk with the given username is found
    }

    public void addBookToLibrary(String title, String author, int publicationYear) {
        // TODO Auto-generated method stub
        Book book = new Book(title, author, publicationYear);
        bookController.addBook(book);
    }
}
