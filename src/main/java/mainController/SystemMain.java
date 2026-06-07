package mainController;

import java.util.Scanner;

import admin.Admin;
import book.Book;
import book.ControllerBooks;
import clerk.ClerkController;

public class SystemMain {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ControllerBooks bookController = new ControllerBooks();

        System.out.println("--------------------------------------------------------");
        System.out.println("Welcome to the Library Management System!");
        while (true) {
            System.out.println("--------------------------------------------------------");
            System.out.println();
            System.out.println("What type of user are you?");
            System.out.println("Please select an option:");
            System.out.println("""
                1. login
                2. Exit
                """);
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    // Call the administrator menu or functionality
                    System.out.println();
                    System.out.println("--------------------------------------------------------");
                    System.out.println("Library menu selected.");
                    System.out.println("--------------------------------------------------------");
                    System.out.println();

                    System.out.println("Please enter your username:");
                    String username = scanner.next();
                    System.out.println("Please enter your password:");
                    String password = scanner.next();
                    Admin admin = new Admin(bookController, new ClerkController());

                    boolean isAdminLoggedIn = admin.login(username, password);

                    if (isAdminLoggedIn) {
                        // Login successful
                        boolean ba = true;
                        while (ba) {
                            System.out.println();
                            System.out.println("--------------------------------------------------------");
                            System.out.println("Welcome, " + username + "!");
                            System.out.println("Administrator menu will be displayed here.");
                            System.out.println("""
                                1. Manage Books
                                2. Manage Clerks
                                3. View Reports
                                4. Logout
                            """);
                            int adminChoice = scanner.nextInt();
                            switch (adminChoice) {
                                case 1:
                                    System.out.println();
                                    System.out.println("--------------------------------------------------------");
                                    System.out.println("Manage Books selected.");
                                    // Call manage books functionality
                                    boolean backToAdminMenu = true;
                                    while (backToAdminMenu) {
                                        System.out.println();
                                        System.out.println("--------------------------------------------------------");
                                        System.out.println("Manage Books Menu:");
                                        System.out.println("""
                                            1. Add Book
                                            2. Remove Book
                                            3. View Books
                                            4. Back to Admin Menu
                                            """);
                                        int bookChoice = scanner.nextInt();
                                        switch (bookChoice) {
                                            case 1:
                                                System.out.println("Add Book selected.");
                                                scanner.nextLine(); // Consume the newline left by nextInt()

                                                String title,
                                                 author;
                                                int publicationYear;
                                                System.out.println("Enter book title:");
                                                title = scanner.next();
                                                System.out.println("Enter book author:");
                                                author = scanner.next();
                                                System.out.println("Enter publication year:");
                                                publicationYear = scanner.nextInt();
                                                // Call add book functionality with the collected information
                                                bookController.addBook(new Book(title, author, publicationYear));
                                                break;
                                            case 2:
                                                System.out.println("-----------------------------------------------");
                                                System.out.println("Remove Book selected.");
                                                // Call remove book functionality
                                                String bookTitle;
                                                System.out.println("Enter the title of the book to remove:");
                                                bookTitle = scanner.next();
                                                // Assuming you have a method to find a book by title, you can implement it in
                                                bookController.removeBook(bookController.findBookByTitle(bookTitle));
                                                break;
                                            case 3:
                                                System.out.println("-----------------------------------------------");
                                                System.out.println("View Books selected.");
                                                // Call view books functionality
                                                bookController.checkBookList();
                                                break;
                                            case 4:
                                                System.out.println("-----------------------------------------------");
                                                System.out.println("Back to Admin Menu selected.");
                                            // Call functionality to go back to the admin menu
                                            default:
                                                System.out.println("Invalid option. Please try again.");
                                        }
                                    }

                                case 2:
                                    System.out.println("Manage Clerks selected.");
                                    System.out.println("-----------------------------------------------");
                                    scanner.nextLine(); // Consume the newline left by nextInt()
                                    String clerkName,
                                     clerkEmail,
                                     clerkPassword,
                                     clerkDateRegistered;
                                    System.out.println("""
                                            1. Add Clerk
                                            2. Remove Clerk
                                            3. View Clerks
                                            4. Back to Admin Menu
                                            """);
                                    // Call manage clerks functionality
                                    int clerkChoice = scanner.nextInt();
                                    switch (clerkChoice) {
                                        case 1:
                                            System.out.println("Add Clerk selected.");
                                            scanner.nextLine(); // Consume the newline left by nextInt()
                                            System.out.println("Enter clerk name:");
                                            clerkName = scanner.nextLine();
                                            System.out.println("Enter clerk email:");
                                            clerkEmail = scanner.nextLine();
                                            System.out.println("Enter clerk password:");
                                            clerkPassword = scanner.nextLine();
                                            System.out.println("Enter date registered:");
                                            clerkDateRegistered = scanner.nextLine();
                                            // Call add clerk functionality with the collected information
                                            admin.addClerk(clerkName, clerkEmail, clerkPassword, clerkDateRegistered);
                                            break;
                                        case 2:
                                            System.out.println("-----------------------------------------------");
                                            System.out.println("Remove Clerk selected.");
                                            // Call remove clerk functionality
                                            String emailToRemove;
                                            System.out.println("Enter the email of the clerk to remove:");
                                            emailToRemove = scanner.next();
                                            // Assuming you have a method to find a clerk by email, you can implement it in
                                            // the ClerkController and call it here to get the Clerk object to remove
                                            admin.removeClerk(admin.clerkController.getClerks().stream()
                                                    .filter(clerk -> clerk.getEmail().equals(emailToRemove)).findFirst()
                                                    .orElse(null));
                                            break;
                                        case 3:
                                            System.out.println("-----------------------------------------------");
                                            System.out.println("View Clerks selected.");
                                            // Call view clerks functionality
                                            admin.checkClerks();
                                            break;
                                        case 4:
                                            System.out.println("-----------------------------------------------");
                                            System.out.println("Back to Admin Menu selected.");
                                            // Call functionality to go back to the admin menu
                                            backToAdminMenu = false;
                                            break;
                                        default:
                                            System.out.println("Invalid option. Please try again.");
                                    }
                                    break;
                                case 3:
                                    System.out.println("View Reports selected.");
                                    System.out.println("-----------------------------------------------");
                                    // Call view reports functionality

                                    break;
                                case 4:
                                    System.out.println("Logging out...");
                                    // Call logout functionality
                                    ba = false;
                                    break;
                                default:
                                    System.out.println("Invalid option. Please try again.");
                                    System.out.println("-----------------------------------------------");
                            }
                        }
                    } else if (admin.clerkController.getClerksByUsername(admin.clerkController.getClerks(), username) != null) {
                        System.out.println("Welcome, " + username + "!");
                        // Call the clerk menu or functionality
                        boolean backToClerkMenu = true;
                        while (backToClerkMenu) {
                            System.out.println("""
                                1. View Books
                                2. add books to the shelf
                                3. remove books from the shelf
                                4. Logout
                            """);
                            int clerkChoice = scanner.nextInt();
                            switch (clerkChoice) {
                                case 1:
                                    System.out.println("View Books selected.");
                                    // Call view books functionality
                                    bookController.checkBookList();
                                    break;
                                case 2:
                                    System.out.println("Add Books to Shelf selected.");
                                    // Call add books to shelf functionality
                                    System.out.print("Enter book title: ");
                                    scanner.nextLine(); // Consume the newline character
                                    String title = scanner.nextLine();
                                    System.out.print("Enter book author: ");
                                    String author = scanner.nextLine();
                                    System.out.print("Enter publication year: ");
                                    int publicationYear = scanner.nextInt();
                                    admin.clerkController.addBookToLibrary(title, author, publicationYear);
                                    break;
                                case 3:
                                    System.out.println("Remove Books from Shelf selected.");
                                    // Call remove books from shelf functionality
                                    System.out.print("Enter the title of the book to remove: ");
                                    scanner.nextLine(); // Consume the newline character
                                    String bookTitleToRemove = scanner.nextLine();
                                    bookController.removeBook(bookController.findBookByTitle(bookTitleToRemove));
                                    break;
                                case 4:
                                    System.out.println("Logging out...");
                                    // Call logout functionality
                                    backToClerkMenu = false;
                                    break;
                                default:
                                    System.out.println("Invalid option. Please try again.");
                            }
                        }
                    } else {
                        // Login failed
                        System.out.println("Make sure you are registered as a clerk or an administrator and try again.");
                    }
                    break;

                case 2:
                    System.out.println("Exiting the system. Goodbye!");
                    return; // Exit the program
                default:
                    System.out.println("Invalid option. Please try again.");
            } // This will keep the program running until the user chooses to exit

        }

    }
    
}
