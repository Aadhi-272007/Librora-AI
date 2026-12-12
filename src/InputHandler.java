import java.util.Scanner;

/** Reads and validates console input so the rest of the program never handles malformed values. */
public class InputHandler {
    private final Scanner scanner;

    public InputHandler(Scanner scanner) {
        this.scanner = scanner;
    }

    /** Keeps asking until the user enters a whole number. */
    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    /** Whole number that must lie between min and max (inclusive). */
    public int readInt(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Value must be between " + min + " and " + max + ".");
        }
    }

    /** Keeps asking until the user enters a non-empty line of text. */
    public String readString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    /** Person name: letters, spaces, dots, apostrophes and hyphens only. */
    public String readName(String prompt) {
        while (true) {
            String name = readString(prompt);
            if (name.matches("[A-Za-z][A-Za-z .'-]*")) {
                return name;
            }
            System.out.println("Name may contain only letters, spaces, '.', ''' and '-'.");
        }
    }
}
