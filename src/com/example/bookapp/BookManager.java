package com.example.bookapp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

/**
 * Manages the collection of books, including adding, displaying, and persisting them.
 */
public class BookManager {

    private final List<AbstractBook> books = new ArrayList<>();
    private static final String FILE_PATH = "books.txt";

    /**
     * Constructor for BookManager. Loads books from the file system.
     */
    public BookManager() {
        loadBooksFromFile();
    }

    /**
     * Adds a book to the library.
     * @param book The book to add.
     */
    public void addBook(AbstractBook book) {
        books.add(book);
        System.out.println("Successfully added: " + book.getTitle());
    }

    /**
     * Displays a list of books in a formatted table.
     * @param bookList The list of books to display.
     */
    private void displayBooksInTable(List<AbstractBook> bookList) {
        if (bookList.isEmpty()) {
            System.out.println("No books to display.");
            return;
        }

        // Print table header
        System.out.println("+--------------------------------------+--------------------------------+------------------+----------+----------+");
        System.out.println("| Title                                | Author                         | Genre            | Pages    | Length   |");
        System.out.println("+--------------------------------------+--------------------------------+------------------+----------+----------+");

        // Print each book as a row in the table
        for (AbstractBook book : bookList) {
            if (book instanceof PrintedBook) {
                PrintedBook pBook = (PrintedBook) book;
                System.out.printf("| %-36s | %-30s | %-16s | %-8d | %-8s |\n",
                        pBook.getTitle(), pBook.getAuthor(), pBook.getGenre(), pBook.getPages(), "N/A");
            } else if (book instanceof AudioBook) {
                AudioBook aBook = (AudioBook) book;
                System.out.printf("| %-36s | %-30s | %-16s | %-8s | %-8.1f |\n",
                        aBook.getTitle(), aBook.getAuthor(), aBook.getGenre(), "N/A", aBook.getLengthInMinutes());
            }
        }

        // Print table footer
        System.out.println("+--------------------------------------+--------------------------------+------------------+----------+----------+");
    }

    /**
     * Requirement 1.1: Display details of the last six (6) books added.
     */
    public void displayLastSixBooks() {
        System.out.println("\n--- Displaying Last 6 Books Added ---");
        displayBooksInTable(books.stream().skip(books.size() > 6 ? books.size() - 6 : 0).collect(Collectors.toList()));
    }

    /**
     * Requirement 3.4: Display details of the last three (3) printed books.
     */
    public void displayLastThreePrintedBooks() {
        System.out.println("\n--- Displaying Last 3 Printed Books ---");
        List<AbstractBook> printedBooks = books.stream().filter(b -> b instanceof PrintedBook).collect(Collectors.toList());
        displayBooksInTable(printedBooks.stream().skip(printedBooks.size() > 3 ? printedBooks.size() - 3 : 0).collect(Collectors.toList()));
    }

    /**
     * Requirement 4.4: Display details of the last three (3) audiobooks.
     */
    public void displayLastThreeAudioBooks() {
        System.out.println("\n--- Displaying Last 3 AudioBooks ---");
        List<AbstractBook> audioBooks = books.stream().filter(b -> b instanceof AudioBook).collect(Collectors.toList());
        displayBooksInTable(audioBooks.stream().skip(audioBooks.size() > 3 ? audioBooks.size() - 3 : 0).collect(Collectors.toList()));
    }

    /**
     * Requirement 1.2: Return the number of books in each genre.
     * @return A map where the key is the genre and the value is the number of books in that genre.
     */
    public Map<String, Long> countBooksByGenre() {
        return books.stream()
                .collect(Collectors.groupingBy(AbstractBook::getGenre, Collectors.counting()));
    }

    /**
     * Requirement 1.3 & 2.2: Return the total cost of all books.
     * @return The total cost of all books in the library.
     */
    public double getTotalCost() {
        return books.stream().mapToDouble(AbstractBook::getCost).sum();
    }

    /**
     * Requirement 3.2: Compute the average pages for all printed books.
     * @return The average number of pages of all printed books.
     */
    public double getAveragePagesOfPrintedBooks() {
        return books.stream()
                .filter(b -> b instanceof PrintedBook)
                .map(b -> (PrintedBook) b)
                .mapToInt(PrintedBook::getPages)
                .average()
                .orElse(0.0);
    }

    /**
     * Requirement 4.2: Compute the average length of all audiobooks.
     * @return The average length of all audiobooks in minutes.
     */
    public double getAverageLengthOfAudioBooks() {
        return books.stream()
                .filter(b -> b instanceof AudioBook)
                .map(b -> (AudioBook) b)
                .mapToDouble(AudioBook::getLengthInMinutes)
                .average()
                .orElse(0.0);
    }

    /**
     * Searches for books by title.
     * @param query The search query.
     */
    public void searchBooks(String query) {
        System.out.println("\n--- Search Results ---");
        List<AbstractBook> results = books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
        displayBooksInTable(results);
    }

    /**
     * Displays all books sorted by title.
     */
    public void displayAllBooksSorted() {
        System.out.println("\n--- All Books (Sorted A-Z) ---");
        displayBooksInTable(books.stream().sorted(Comparator.comparing(AbstractBook::getTitle)).collect(Collectors.toList()));
    }

    /**
     * Displays a random book from the library.
     */
    public void displayRandomBook() {
        System.out.println("\n--- Surprise Recommendation ---");
        if (books.isEmpty()) {
            System.out.println("No books in the library to recommend.");
        } else {
            Random random = new Random();
            AbstractBook randomBook = books.get(random.nextInt(books.size()));
            System.out.println(randomBook.getDetails());
        }
        System.out.println("-----------------------------");
    }

    /**
     * Requirement 6: File Handling - Writing. Saves the current list of books to a file.
     */
    public void saveBooksToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write("title,author,genre,length,pages,booktype\n"); // Header
            for (AbstractBook book : books) {
                String line;
                if (book instanceof PrintedBook) {
                    PrintedBook pBook = (PrintedBook) book;
                    line = String.format("\"%s\",\"%s\",\"%s\",N/A,%d,printedBook",
                            pBook.getTitle(), pBook.getAuthor(), pBook.getGenre(), pBook.getPages());
                } else {
                    AudioBook aBook = (AudioBook) book;
                    line = String.format("\"%s\",\"%s\",\"%s\",%.1f,N/A,audioBook",
                            aBook.getTitle(), aBook.getAuthor(), aBook.getGenre(), aBook.getLengthInMinutes());
                }
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Successfully saved " + books.size() + " books to " + FILE_PATH);
        } catch (IOException e) {
            System.err.println("Error saving books to file: " + e.getMessage());
        }
    }

    /**
     * Requirement 6: File Handling - Reading. Loads the list of books from a file.
     */
    public void loadBooksFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            books.clear();
            String line;
            reader.readLine(); // Skip header line

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
                if (parts.length < 6) continue;

                String title = parts[0].replace("\"", "");
                String author = parts[1].replace("\"", "");
                String genre = parts[2].replace("\"", "");
                String lengthStr = parts[3];
                String pagesStr = parts[4];
                String bookType = parts[5];

                try {
                    if ("printedBook".equalsIgnoreCase(bookType)) {
                        int pages = Integer.parseInt(pagesStr);
                        books.add(new PrintedBook(title, author, genre, pages));
                    } else if ("audioBook".equalsIgnoreCase(bookType)) {
                        double length = Double.parseDouble(lengthStr);
                        books.add(new AudioBook(title, author, genre, length));
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Skipping malformed line in file: " + line);
                }
            }
            System.out.println("Loaded " + books.size() + " books from " + FILE_PATH);
        } catch (IOException e) {
            System.out.println("No existing book file found. Starting with an empty library.");
        }
    }
}