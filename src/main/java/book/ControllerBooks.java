package book;

import java.util.ArrayList;
import java.util.List;

public class ControllerBooks {

    List<Book> books;
    public ControllerBooks() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        if (book != null) {
            System.out.println("Book added: " + book.getTitle() + " by author: " + book.getAuthor());
        } else {
            System.out.println("Failed to add book. Book information is incomplete.");
        }
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public List<Book> getBooks() {
        return books;
    }

    public void checkBookList() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
        } else {
            System.out.println("Books:");
            for (Book book : books) {
                System.out.println("Title: " + book.getTitle() + ", Author: " + book.getAuthor() + ", Publication Year: " + book.getPublicationYear());
            }
        }
    }

    public Book findBookByTitle(String bookTitle) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findBookByTitle'");
    }

}
