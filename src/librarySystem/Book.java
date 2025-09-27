package librarySystem;


public class Book {
 private String title;
 private String author;
 private int quantity;

 

 public Book(String title, String author, int quantity) {
     this.title = title;
     this.author = author;
     this.quantity = quantity;
 }

 // Getters
 public String getTitle() {
     return title;
 }

 public String getAuthor() {
     return author;
 }

 public int getQuantity() {
     return quantity;
 }

 // Setter for quantity
 public void setQuantity(int quantity) {
     this.quantity = quantity;
 }

 // Helper method to add to the current quantity
 public void addQuantity(int amount) {
     this.quantity += amount;
 }

 // Helper method to remove from the current quantity
 public void removeQuantity(int amount) {
     this.quantity -= amount;
 }

 @Override
 public String toString() {
     return "Title: '" + title + "', Author: '" + author + "', Quantity: " + quantity;
 }
}