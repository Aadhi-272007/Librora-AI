/** Thrown when a library operation cannot be completed (unknown ID, already issued, and so on). */
public class LibraryException extends Exception {
    public LibraryException(String message) {
        super(message);
    }
}
