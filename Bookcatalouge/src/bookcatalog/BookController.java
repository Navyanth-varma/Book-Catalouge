package bookcatalog;

import java.util.ArrayList;
import java.util.List;

public class BookController {
    private final List<Book> books = new ArrayList<>();
    private final BookView view;

    public BookController(BookView view) {
        this.view = view;
        // Add some initial data for demonstration
        books.add(new Book("978-0321765723", "Effective Java", "Joshua Bloch", 45.00, "Programming"));
        books.add(new Book("978-0743273565", "The Great Gatsby", "F. Scott Fitzgerald", 12.99, "Classic Fiction"));
    }

    public void addBook() {
        Book book = view.createBook();
        // Basic validation for ISBN to ensure it's not empty, etc.
        if (book.getIsbn() != null && !book.getIsbn().trim().isEmpty()) {
            boolean isbnExists = books.stream().anyMatch(b -> b.getIsbn().equalsIgnoreCase(book.getIsbn()));
            if (isbnExists) {
                view.displayMessage("❌ Book with ISBN " + book.getIsbn() + " already exists. Cannot add duplicate.");
            } else {
                books.add(book);
                view.displayMessage("✅ Book added successfully!\n");
            }
        } else {
            view.displayMessage("❌ Book ISBN cannot be empty. Book not added.");
        }
    }

    public void showAllBooks() {
        view.displayBooks(books);
    }

    public void updateBook() {
        String isbnToUpdate = view.getBookIsbnToUpdate();
        boolean found = false;
        for (Book book : books) {
            if (book.getIsbn().equalsIgnoreCase(isbnToUpdate)) {
                Book updatedDetails = view.getBookUpdateDetails();
                book.setTitle(updatedDetails.getTitle());
                book.setAuthor(updatedDetails.getAuthor());
                book.setGenre(updatedDetails.getGenre());
                book.setPrice(updatedDetails.getPrice());
                view.displayMessage("🔄 Book updated successfully!\n");
                found = true;
                break;
            }
        }
        if (!found) {
            view.displayMessage("❌ Book with ISBN " + isbnToUpdate + " not found.\n");
        }
    }

    public void deleteBook() {
        String isbnToDelete = view.getBookIsbnToDelete();
        boolean removed = books.removeIf(book -> book.getIsbn().equalsIgnoreCase(isbnToDelete));
        if (removed) {
            view.displayMessage("🗑️ Book deleted successfully!\n");
        } else {
            view.displayMessage("❌ Book with ISBN " + isbnToDelete + " not found.\n");
        }
    }
}