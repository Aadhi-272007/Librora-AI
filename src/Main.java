import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/** Runs the application menu and the user flow of the Library Management System. */
public class Main {
    private static final int EXIT_OPTION = 7;
    private static final int MAX_ID = Integer.MAX_VALUE;

    private final Library library = new Library();
    private final InputHandler input;

    public Main(InputHandler input) {
        this.input = input;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new Main(new InputHandler(scanner)).run();
        } catch (NoSuchElementException e) {
            // Input ended unexpectedly (for example Ctrl+D), so exit cleanly
            System.out.println("\nInput closed. Exiting application.");
        }
    }

    private void run() {
        int choice;
        do {
            displayMenu();
            choice = input.readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> addBook();
                case 2 -> viewBooks();
                case 3 -> searchBook();
                case 4 -> issueBook();
                case 5 -> returnBook();
                case 6 -> removeBook();
                case EXIT_OPTION -> System.out.println("Thank you for using the Library Management System. Goodbye!");
                default -> System.out.println("Invalid choice. Please enter a number from 1 to " + EXIT_OPTION + ".");
            }
        } while (choice != EXIT_OPTION);
    }

    private void displayMenu() {
        System.out.println("\n===== Library Management System =====");
        System.out.println("1. Add Book");
        System.out.println("2. View Books");
        System.out.println("3. Search Book");
        System.out.println("4. Issue Book");
        System.out.println("5. Return Book");
        System.out.println("6. Remove Book");
        System.out.println("7. Exit");
    }

    private void addBook() {
        int bookId = readBookId();
        if (library.containsBook(bookId)) {
            System.out.println("A book with ID " + bookId + " already exists.");
            return;
        }
        String title = input.readString("Enter book title: ");
        String author = input.readString("Enter author name: ");
        try {
            library.addBook(new Book(bookId, title, author));
            System.out.println("Book added successfully.");
        } catch (LibraryException e) {
            System.out.println("Could not add book. " + e.getMessage());
        }
    }

    private void viewBooks() {
        System.out.println("1. All books");
        System.out.println("2. Available books only");
        System.out.println("3. All books sorted by title (A-Z)");
        int choice = input.readInt("Enter your choice: ", 1, 3);
        List<Book> books = switch (choice) {
            case 1 -> library.getAllBooks();
            case 2 -> library.getAvailableBooks();
            default -> library.getBooksSortedByTitle();
        };
        if (books.isEmpty()) {
            System.out.println("No books to display.");
        } else {
            printBooks(books);
        }
    }

    private void searchBook() {
        System.out.println("1. Search by ID");
        System.out.println("2. Search by title");
        int choice = input.readInt("Enter your choice: ", 1, 2);
        if (choice == 1) {
            try {
                Book book = library.findBookById(readBookId());
                printBooks(List.of(book));
            } catch (LibraryException e) {
                System.out.println(e.getMessage());
            }
        } else {
            String keyword = input.readString("Enter title or part of the title: ");
            List<Book> matches = library.searchByTitle(keyword);
            if (matches.isEmpty()) {
                System.out.println("No books found matching '" + keyword + "'.");
            } else {
                printBooks(matches);
            }
        }
    }

    private void issueBook() {
        int bookId = readBookId();
        String memberName = input.readName("Enter member name: ");
        try {
            Book book = library.issueBook(bookId, memberName);
            System.out.println("Book Issued Successfully.");
            System.out.println("Book ID: " + book.getBookId());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Status: Issued");
            System.out.println("Issued To: " + book.getIssuedTo());
        } catch (LibraryException e) {
            System.out.println("Issue failed. " + e.getMessage());
        }
    }

    private void returnBook() {
        try {
            Book book = library.returnBook(readBookId());
            System.out.println("Book Returned Successfully.");
            System.out.println("Book ID: " + book.getBookId());
            System.out.println("Title: " + book.getTitle());
            System.out.println("Status: Available");
        } catch (LibraryException e) {
            System.out.println("Return failed. " + e.getMessage());
        }
    }

    private void removeBook() {
        try {
            Book book = library.removeBook(readBookId());
            System.out.println("Book Removed Successfully.");
            System.out.println("Book ID: " + book.getBookId());
            System.out.println("Title: " + book.getTitle());
        } catch (LibraryException e) {
            System.out.println("Remove failed. " + e.getMessage());
        }
    }

    private int readBookId() {
        return input.readInt("Enter book ID (positive number): ", 1, MAX_ID);
    }

    private void printBooks(List<Book> books) {
        String line = "-".repeat(85);
        System.out.println(line);
        System.out.printf("%-6s %-30s %-22s %-24s%n", "ID", "Title", "Author", "Status");
        System.out.println(line);
        for (Book book : books) {
            System.out.printf("%-6d %-30s %-22s %-24s%n",
                    book.getBookId(), book.getTitle(), book.getAuthor(), book.getStatus());
        }
        System.out.println(line);
    }
}
