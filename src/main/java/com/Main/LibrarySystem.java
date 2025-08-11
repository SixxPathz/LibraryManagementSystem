package com.Main;

import java.util.ArrayList;
import java.util.Scanner;

public class LibrarySystem {
    public static void main(String[] args) {
        // Welcome message
        System.out.println("Welcome to the Library System!");
        
        // Variables for library capacity check
        int bookCount = 0;
        int libraryCapacity = 100;
        
        // Check if library is full
        if (bookCount >= libraryCapacity) {
            System.out.println("Library is full! Cannot accept more books.");
        } else {
            System.out.println("Library can accept " + (libraryCapacity - bookCount) + " more books.");
        }
        
        // Using ArrayList to store book titles
        ArrayList<String> bookTitles = new ArrayList<String>();
        bookTitles.add("The Great Gatsby");
        bookTitles.add("To Kill a Mockingbird");
        bookTitles.add("1984");
        
        System.out.println("\nBook titles in collection:");
        for (int i = 0; i < bookTitles.size(); i++) {
            System.out.println((i + 1) + ". " + bookTitles.get(i));
        }
        
        // Create library and add some books
        LibraryManager library = new LibraryManager();
        
        Book book1 = new Book("The Great Gatsby", "F. Scott Fitzgerald");
        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee");
        Book book3 = new Book("1984", "George Orwell");
        
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        
        // Menu system with exception handling
        Scanner scanner = new Scanner(System.in);
        int choice = 0;
        
        do {
            System.out.println("\n=== Library Management System Menu ===");
            System.out.println("1. Add a new book");
            System.out.println("2. Remove a book");
            System.out.println("3. Display all books");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
            
            try {
                choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        library.addBookMenu();
                        break;
                    case 2:
                        library.removeBookMenu();
                        break;
                    case 3:
                        library.displayBooksMenu();
                        break;
                    case 4:
                        System.out.println("Thank you for using the Library Management System!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 4.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
            
        } while (choice != 4);
        
        scanner.close();
        library.closeScanner();
        
    try {
        int[] arr = {1, 2, 3};
        int c = arr[5]/0;
    } catch (ArithmeticException e) {
        System.out.println("Error: " + e.getMessage());
    }catch (ArrayIndexOutOfBoundsException e) {
        System.out.println("Error: " + e.getStackTrace());
    }
    
    }


}
