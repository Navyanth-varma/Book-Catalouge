package bookcatalog;

public class Main {
    public static void main(String[] args) {
        BookView view = new BookView();
        BookController controller = new BookController(view);

        while (true) {
            int choice = view.getMenuChoice();

            switch (choice) {
                case 1:
                    controller.addBook();
                    break;
                case 2:
                    controller.showAllBooks();
                    break;
                case 3:
                    controller.updateBook();
                    break;
                case 4:
                    controller.deleteBook();
                    break;
                case 5:
                    view.displayMessage("Exiting the Book Catalog application...");
                    return; // Exit the program
                default:
                    view.displayMessage("Invalid choice! Please try again.");
            }
        }
    }
}