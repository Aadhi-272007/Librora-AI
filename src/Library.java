import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** Manages the collection of books and all library operations (the business logic). */
public class Library {
    // A TreeMap gives fast lookup by book ID and keeps the books ordered by ID automatically
    private final Map<Integer, Book> books = new TreeMap<>();

    public boolean containsBook(int bookId) {
        return books.containsKey(bookId);
    }

    public void addBook(Book book) throws LibraryException {
        if (books.containsKey(book.getBookId())) {
            throw new LibraryException("A book with ID " + book.getBookId() + " already exists.");
        }
        books.put(book.getBookId(), book);
    }

    public Book findBookById(int bookId) throws LibraryException {
        Book book = books.get(bookId);
        if (book == null) {
            throw new LibraryException("No book found with ID " + bookId + ".");
        }
        return book;
    }

    /** Case-insensitive partial match on the title. */
    public List<Book> searchByTitle(String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        List<Book> matches = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(lowerKeyword)) {
                matches.add(book);
            }
        }
        return matches;
    }

    public Book issueBook(int bookId, String memberName) throws LibraryException {
        Book book = findBookById(bookId);
        if (!book.isAvailable()) {
            throw new LibraryException("This book is already issued to " + book.getIssuedTo() + ".");
        }
        book.issueTo(memberName);
        return book;
    }

    public Book returnBook(int bookId) throws LibraryException {
        Book book = findBookById(bookId);
        if (book.isAvailable()) {
            throw new LibraryException("This book is not currently issued.");
        }
        book.markReturned();
        return book;
    }

    /** A book that is still issued cannot be removed, otherwise the loan record would be lost. */
    public Book removeBook(int bookId) throws LibraryException {
        Book book = findBookById(bookId);
        if (!book.isAvailable()) {
            throw new LibraryException("This book is currently issued to " + book.getIssuedTo()
                    + ". Return it before removing it.");
        }
        books.remove(bookId);
        return book;
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public List<Book> getAvailableBooks() {
        List<Book> available = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.isAvailable()) {
                available.add(book);
            }
        }
        return available;
    }

    public List<Book> getBooksSortedByTitle() {
        List<Book> sorted = new ArrayList<>(books.values());
        sorted.sort(Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER));
        return sorted;
    }
}
