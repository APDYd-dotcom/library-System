package librarySystem;


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Library {

 // Using a HashMap for efficient book lookup by title (Key: String title, Value: Book object)
 private static Map<String, Book> library = new HashMap<>();
 private static Scanner scanner = new Scanner(System.in);

 public static void main(String[] args) {
     while (true) {
         displayMenu();
         int choice = getUserChoice();

         // Switch statement to handle user menu selection
         switch (choice) {
             case 1:
                 addBook();
                 break;
             case 2:
                 borrowBook();
                 break;
             case 3:
                 returnBook();
                 break;
             case 4:
                 System.out.println("\nExiting the Library System. Goodbye!");
                 scanner.close(); // Close the scanner to prevent resource leaks
                 return; // Exit the main method, terminating the program
             default:
                 System.out.println("\nError: Invalid choice. Please enter a number between 1 and 4.");
         }
     }
 }

 private static void displayMenu() {
     System.out.println("\n--- Library System Menu ---");
     System.out.println("1. Add Books");
     System.out.println("2. Borrow Books");
     System.out.println("3. Return Books");
     System.out.println("4. Exit");
     System.out.print("Please enter your choice: ");
 }

 private static int getUserChoice() {
     try {
         int choice = Integer.parseInt(scanner.nextLine());
         return choice;
     } catch (NumberFormatException e) {
         return -1; // Return an invalid choice to be handled by the switch default case
     }
 }

 private static void addBook() {
     System.out.print("Enter book title: ");
     String title = scanner.nextLine();
     System.out.print("Enter book author: ");
     String author = scanner.nextLine();
     
     int quantity;
     try {
         System.out.print("Enter quantity: ");
         quantity = Integer.parseInt(scanner.nextLine());
         if (quantity <= 0) {
             System.out.println("Error: Quantity must be a positive number.");
             return;
         }
     } catch (NumberFormatException e) {
         System.out.println("Error: Invalid input for quantity. Please enter a whole number.");
         return;
     }

     // Nested control structure: if-else to check for existing book
     if (library.containsKey(title)) {
         // Book exists, update quantity
         Book existingBook = library.get(title);
         existingBook.addQuantity(quantity);
         System.out.println("\nSuccess: Quantity updated for '" + title + "'. New quantity: " + existingBook.getQuantity());
     } else {
         // New book, add it to the library
         Book newBook = new Book(title, author, quantity);
         library.put(title, newBook);
         System.out.println("\nSuccess: New book '" + title + "' added to the library.");
     }
 }

 private static void borrowBook() {
     System.out.print("Enter the title of the book to borrow: ");
     String title = scanner.nextLine();

     if (library.containsKey(title)) {
         Book book = library.get(title);
         int available = book.getQuantity();
         
         if (available == 0) {
             System.out.println("Sorry, '" + title + "' is currently out of stock.");
             return;
         }

         System.out.println("There are " + available + " copies of '" + title + "' available.");
         System.out.print("Enter the number of books to borrow: ");

         int borrowCount;
         try {
             borrowCount = Integer.parseInt(scanner.nextLine());
             if (borrowCount <= 0) {
                 System.out.println("Error: Number of books to borrow must be positive.");
                 return;
             }
         } catch (NumberFormatException e) {
             System.out.println("Error: Invalid input. Please enter a whole number.");
             return;
         }

         // Nested control structure: if-else to check for availability
         if (borrowCount <= available) {
             book.removeQuantity(borrowCount);
             System.out.println("\nSuccess: You have borrowed " + borrowCount + " copies of '" + title + "'.");
             System.out.println("Remaining quantity: " + book.getQuantity());
         } else {
             System.out.println("\nError: Insufficient stock. Only " + available + " copies are available to borrow.");
         }
     } else {
         System.out.println("\nError: This book does not exist in the library system.");
     }
 }

 private static void returnBook() {
     System.out.print("Enter the title of the book to return: ");
     String title = scanner.nextLine();

     // Check if the book belongs to the library system
     if (library.containsKey(title)) {
         int returnCount;
         try {
             System.out.print("Enter the number of books to return: ");
             returnCount = Integer.parseInt(scanner.nextLine());
             if (returnCount <= 0) {
                 System.out.println("Error: Number of books to return must be positive.");
                 return;
             }
         } catch (NumberFormatException e) {
             System.out.println("Error: Invalid input. Please enter a whole number.");
             return;
         }

         Book book = library.get(title);
         book.addQuantity(returnCount);
         System.out.println("\nSuccess: " + returnCount + " copies of '" + title + "' have been returned.");
         System.out.println("New quantity: " + book.getQuantity());
     } else {
         System.out.println("\nError: This book does not belong to our library system. Return failed.");
     }
 }
}