package com.Main;

import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManager {
    // Store books in ArrayList
    private ArrayList<Book> books;
    private Scanner scanner;
    
    // Constructor
    public LibraryManager() {
        books = new ArrayList<Book>();
        scanner = new Scanner(System.in);
    }
    
    // Add a book to the library
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }
    
    // Remove a book by title
    public void removeBook(String title) throws BookNotFoundException {
        boolean found = false;
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getTitle().equalsIgnoreCase(title)) {
                Book removedBook = books.remove(i);
                System.out.println("Book removed: " + removedBook.getTitle());
                found = true;
                break;
            }
        }
        
        if (!found) {
            throw new BookNotFoundException("Book with title '" + title + "' not found in the library.");
        }
    }
    
    // List all books in the library
    public void listAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            System.out.println("Books in the library:");
            for (int i = 0; i < books.size(); i++) {
                System.out.println((i + 1) + ". " + books.get(i));
            }
        }
    }
    
    // Get total number of books
    public int getBookCount() {
        return books.size();
    }
    
    // Menu method to add a book
    public void addBookMenu() {
        System.out.println("\n=== Add New Book ===");
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter book author: ");
        String author = scanner.nextLine();
        
        if (title.trim().isEmpty() || author.trim().isEmpty()) {
            System.out.println("Title and author cannot be empty!");
            return;
        }
        
        Book newBook = new Book(title, author);
        addBook(newBook);
        System.out.println("Book added successfully!");
    }
    
    // Menu method to remove a book
    public void removeBookMenu() {
        System.out.println("\n=== Remove Book ===");
        System.out.print("Enter the title of the book to remove: ");
        String title = scanner.nextLine();
        
        if (title.trim().isEmpty()) {
            System.out.println("Title cannot be empty!");
            return;
        }
        
        try {
            removeBook(title);
            System.out.println("Book removed successfully!");
        } catch (BookNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    // Menu method to display books
    public void displayBooksMenu() {
        System.out.println("\n=== Display All Books ===");
        listAllBooks();
    }
    
    // Close the scanner
    public void closeScanner() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
