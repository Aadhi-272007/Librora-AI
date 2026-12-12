/** Stores the details of one book, including whether it is available or issued. */
public class Book {
    private final int bookId;
    private final String title;
    private final String author;
    private boolean isAvailable;
    private String issuedTo;   // name of the member holding the book, null when available

    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
        this.issuedTo = null;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    public void issueTo(String memberName) {
        this.isAvailable = false;
        this.issuedTo = memberName;
    }

    public void markReturned() {
        this.isAvailable = true;
        this.issuedTo = null;
    }

    public String getStatus() {
        return isAvailable ? "Available" : "Issued to " + issuedTo;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Title: %s | Author: %s | Status: %s",
                bookId, title, author, getStatus());
    }
}
