package com.example.bookapp;

/**
 * OOP Concept: Inheritance
 * AudioBook is another specific type of AbstractBook. It also 'extends' AbstractBook
 * and adds its own unique properties (lengthInMinutes) and behavior.
 */
public class AudioBook extends AbstractBook {

    // Cost is half the cost of a single printed page ($10 / 2 = $5)
    private static final double COST_PER_MINUTE = 5.0;

    /**
     * OOP Concept: Encapsulation
     * The 'lengthInMinutes' field is private.
     */
    private final double lengthInMinutes;

    /**
     * Constructor for AudioBook.
     * @param title The title of the book.
     * @param author The author of the book.
     * @param genre The genre of the book.
     * @param lengthInMinutes The length of the audiobook in minutes.
     */
    public AudioBook(String title, String author, String genre, double lengthInMinutes) {
        super(title, author, genre);
        this.lengthInMinutes = lengthInMinutes;
    }

    /**
     * @return The length of the audiobook in minutes.
     */
    public double getLengthInMinutes() {
        return lengthInMinutes;
    }

    /**
     * @return The length of the audiobook in minutes.
     */
    public double getLength() {
        return lengthInMinutes;
    }

    /**
     * OOP Concept: Polymorphism
     * This method also overrides the abstract getCost() method, providing a
     * specific implementation for calculating the cost of an AudioBook.
     * @return The cost of the audiobook.
     */
    @Override
    public double getCost() {
        return this.lengthInMinutes * COST_PER_MINUTE;
    }

    /**
     * @return A string containing the details of the audiobook.
     */
    @Override
    public String getDetails() {
        return String.format("'%s' by %s (%s) - %.1f minutes. Cost: $%.2f",
                title, author, genre, lengthInMinutes, getCost());
    }
}