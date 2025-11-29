import com.example.bookapp.AudioBook;
import com.example.bookapp.BookManager;
import com.example.bookapp.PrintedBook;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Requirement 5: Command-line application
 * This class provides a user-friendly menu to interact with the BookManager.
 */
public class Main {

    private static final BookManager bookManager = new BookManager();
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * The main entry point of the application.
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        System.out.println("Welcome to the Digital Library Management System!");

        // Main application loop
        try {
            while (true) {
                printMenu();
                int choice = getIntegerInput("Enter your choice: ");

                // Process user choice
                switch (choice) {
                    case 1:
                        addPrintedBook();
                        break;
                    case 2:
                        addAudioBook();
                        break;
                    case 3:
                        bookManager.displayLastSixBooks();
                        break;
                    case 4:
                        bookManager.displayLastThreePrintedBooks();
                        break;
                    case 5:
                        bookManager.displayLastThreeAudioBooks();
                        break;
                    case 6:
                        displayStats();
                        break;
                    case 7:
                        bookManager.saveBooksToFile();
                        break;
                    case 8:
                        searchForBook();
                        break;
                    case 9:
                        bookManager.displayAllBooksSorted();
                        break;
                    case 10:
                        bookManager.displayRandomBook();
                        break;
                    case 11:
                        System.out.println("Exiting application. Goodbye!");
                        bookManager.saveBooksToFile(); // Auto-save on exit
                        return;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 11.");
                }
            }
        } finally {
            scanner.close(); // Close the scanner to prevent resource leaks
        }
    }

    /**
     * Prints the main menu to the console.
     */
    private static void printMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Add a new Printed Book");
        System.out.println("2. Add a new AudioBook");
        System.out.println("3. Display last 6 books added");
        System.out.println("4. Display last 3 printed books");
        System.out.println("5. Display last 3 audiobooks");
        System.out.println("6. Show library statistics");
        System.out.println("7. Save library to file");
        System.out.println("8. Search for a book");
        System.out.println("9. Display all books sorted A–Z");
        System.out.println("10. Surprise me (Random recommendation)");
        System.out.println("11. Exit");
    }

    /**
     * Prompts for and adds a new PrintedBook.
     */
    private static void addPrintedBook() {
        String title = getStringInput("Enter title: ");
        String author = getStringInput("Enter author: ");
        String genre = getStringInput("Enter genre: ");
        int pages = getIntegerInput("Enter number of pages: ");
        bookManager.addBook(new PrintedBook(title, author, genre, pages));
    }

    /**
     * Prompts for and adds a new AudioBook.
     */
    private static void addAudioBook() {
        String title = getStringInput("Enter title: ");
        String author = getStringInput("Enter author: ");
        String genre = getStringInput("Enter genre: ");
        double length = getDoubleInput("Enter length in minutes: ");
        bookManager.addBook(new AudioBook(title, author, genre, length));
    }

    /**
     * Displays statistics about the library.
     */
    private static void displayStats() {
        System.out.println("\n--- Library Statistics ---");
        System.out.printf("Total cost of all books: $%.2f%n", bookManager.getTotalCost());
        System.out.println("Book count by genre:");
        bookManager.countBooksByGenre().forEach((genre, count) ->
                System.out.printf("  - %s: %d%n", genre, count));
        System.out.printf("Average pages of printed books: %.2f%n", bookManager.getAveragePagesOfPrintedBooks());
        System.out.printf("Average length of audiobooks (minutes): %.2f%n", bookManager.getAverageLengthOfAudioBooks());
        System.out.println("--------------------------");
    }

    private static void searchForBook() {
        String query = getStringInput("Enter a title to search for: ");
        bookManager.searchBooks(query);
    }

    /**
     * Safely gets an integer from the user.
     * @param prompt The message to display to the user.
     * @return The integer entered by the user.
     */
    private static int getIntegerInput(String prompt) {
        System.out.print(prompt);
        while (true) {
            try {
                int value = scanner.nextInt();
                scanner.nextLine(); // Consume the rest of the line
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.nextLine(); // Consume the invalid input
                System.out.print(prompt); // Re-prompt
            }
        }
    }

    /**
     * Safely gets a double from the user.
     * @param prompt The message to display to the user.
     * @return The double entered by the user.
     */
    private static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        while (true) {
            try {
                double value = scanner.nextDouble();
                scanner.nextLine(); // Consume the rest of the line
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Consume the invalid input
                System.out.print(prompt); // Re-prompt
            }
        }
    }

    /**
     * Safely gets a String from the user.
     * @param prompt The message to display to the user.
     * @return The String entered by the user.
     */
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}