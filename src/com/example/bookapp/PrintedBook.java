package com.example.bookapp;

/**
 * OOP Concept: Inheritance
 * PrintedBook is a specific type of AbstractBook. It 'extends' AbstractBook,
 * inheriting its fields and methods, and adds its own specific properties (pages)
 * and behavior (cost calculation).
 */
public class PrintedBook extends AbstractBook {

    private static final double COST_PER_PAGE = 10.0;

    /**
     * OOP Concept: Encapsulation
     * The 'pages' field is private, accessible only within this class.
     */
    private final int pages;

    /**
     * Constructor for PrintedBook.
     * @param title The title of the book.
     * @param author The author of the book.
     * @param genre The genre of the book.
     * @param pages The number of pages in the book.
     */
    public PrintedBook(String title, String author, String genre, int pages) {
        super(title, author, genre);
        this.pages = pages;
    }

    /**
     * @return The number of pages in the book.
     */
    public int getPages() {
        return pages;
    }

    /**
     * @return The number of pages in the book.
     */
    public int getPage() {
        return pages;
    }

    /**
     * OOP Concept: Polymorphism
     * This method overrides the abstract getCost() method from the parent class.
     * It provides a specific implementation for calculating the cost of a PrintedBook.
     * @return The cost of the printed book.
     */
    @Override
    public double getCost() {
        return this.pages * COST_PER_PAGE;
    }

    /**
     * @return A string containing the details of the printed book.
     */
    @Override
    public String getDetails() {
        return String.format("'%s' by %s (%s) - %d pages. Cost: $%.2f",
                title, author, genre, pages, getCost());
    }
}