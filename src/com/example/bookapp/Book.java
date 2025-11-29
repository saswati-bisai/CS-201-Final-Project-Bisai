package com.example.bookapp;

/**
 * OOP Concept: Abstraction
 * This interface defines the essential contract for any book in the system.
 * It specifies what a book object must be able to do (e.g., provide its cost and details)
 * without defining how it does it. This separates the "what" from the "how".
 */
public interface Book {

     //@return The title of the book.

    String getTitle();


     //@return The author of the book.

    String getAuthor();


     //@return The genre of the book.

    String getGenre();


     //Abstract method to be implemented by concrete classes to calculate their specific cost.
     //@return The cost of the book.

    double getCost();


     //@return A string containing the details of the book.

    String getDetails();
}