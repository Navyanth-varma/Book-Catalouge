package bookcatalog;

import java.util.List;
import java.util.Scanner;

public class BookView {
    private final Scanner scanner = new Scanner(System.in);

    public void displayBooks(List<Book> books) {
        System.out.println("\n-------- Book Catalog --------");
        if (books.isEmpty()) {
            System.out.println("No books in the catalog.");
            System.out.println("-----------------------------");
            return;
        }
        for (Book book : books) {
            System.out.println("ISBN: " + book.getIsbn());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Author: " + book.getAuthor());
            System.out.printf("Price: $%.2f\n", book.getPrice());
            System.out.println("Genre: " + book.getGenre());
            System.out.println("-----------------------------");
        }
    }

    public Book createBook() {
        Book book = new Book();
        System.out.println("------- Enter New Book Details -------");
        System.out.print("Enter Book ISBN: ");
        book.setIsbn(scanner.nextLine());
        System.out.print("Enter Book Title: ");
        book.setTitle(scanner.nextLine());
        System.out.print("Enter Book Author: ");
        book.setAuthor(scanner.nextLine());
        System.out.print("Enter Book Genre: ");
        book.setGenre(scanner.nextLine());
        System.out.print("Enter Book Price: ");
        // Input validation for price could be added here
        try {
            book.setPrice(scanner.nextDouble());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid price entered. Please enter a number.");
            book.setPrice(0.0); // Default to 0 or handle error appropriately
        }
        scanner.nextLine(); // Consume the newline character
        return book;
    }

    public String getBookIsbnToUpdate() {
        System.out.print("Enter ISBN of the book to update: ");
        return scanner.nextLine();
    }

    public String getBookIsbnToDelete() {
        System.out.print("Enter ISBN of the book to delete: ");
        return scanner.nextLine();
    }

    public Book getBookUpdateDetails() {
        Book updatedBook = new Book();
        System.out.print("Enter new Title: ");
        updatedBook.setTitle(scanner.nextLine());
        System.out.print("Enter new Author: ");
        updatedBook.setAuthor(scanner.nextLine());
        System.out.print("Enter new Genre: ");
        updatedBook.setGenre(scanner.nextLine());
        System.out.print("Enter new Price: ");
        try {
            updatedBook.setPrice(scanner.nextDouble());
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid price entered. Please enter a number.");
            updatedBook.setPrice(0.0);
        }
        scanner.nextLine(); // Consume the newline character
        return updatedBook;
    }

    public int getMenuChoice() {
        System.out.println("\n📚==== Book Catalog Menu ====");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Update Book");
        System.out.println("4. Delete Book");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
        int choice = -1;
        try {
            choice = scanner.nextInt();
        } catch (java.util.InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number.");
        }
        scanner.nextLine(); // Consume the newline character
        return choice;
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}