package com.Main;

public class BookNotFoundException extends Exception {
    
    // Constructor with custom message
    public BookNotFoundException(String message) {
        super(message);
    }
    
    // Default constructor
    public BookNotFoundException() {
        super("Book not found in the library.");
    }
}
