package com.example.bookapp;

/**
 * OOP Concept: Abstraction & Inheritance
 * This abstract class provides a partial implementation of the Book interface.
 * It contains common fields (title, author, genre) and methods that all book types will share.
 * Subclasses (PrintedBook, AudioBook) will inherit this common functionality.
 * It's 'abstract' because it doesn't provide a complete implementation (getCost() is abstract).
 */
public abstract class AbstractBook implements Book {

    /**
     * OOP Concept: Encapsulation
     * Fields are 'protected', meaning they are accessible only within this class and its subclasses.
     * This hides the internal state from the outside world.
     */
    protected String title;
    protected String author;
    protected String genre;

    /**
     * Constructor for AbstractBook.
     * @param title The title of the book.
     * @param author The author of the book.
     * @param genre The genre of the book.
     */
    public AbstractBook(String title, String author, String genre) {
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    /**
     * @return The title of the book.
     */
    @Override
    public String getTitle() {
        return title;
    }

    /**
     * @return The author of the book.
     */
    @Override
    public String getAuthor() {
        return author;
    }

    /**
     * @return The genre of the book.
     */
    @Override
    public String getGenre() {
        return genre;
    }
}