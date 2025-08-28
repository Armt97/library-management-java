// Class to represent a Book item in the library
public class Book extends LibraryItem {
    private String author; // Author of the book
    private int numPages;  // Number of pages in the book

    // Constructor for Book
    public Book(int id, String title, int year, String author, int numPages) {
        super(id, title, year, 28); // Call parent constructor with max 28 borrow days for Books
        this.author = author;
        this.numPages = numPages;
    }

    // Override method to display detailed information about the book
    @Override
    public void displayDetails() {
        System.out.println("Selected item is:");
        System.out.println("Type: Book");
        System.out.println("Title: " + title);
        System.out.println("ID: " + id);
        System.out.println("Year: " + year);
        System.out.println("Average Rating: " + averageRating);
        System.out.println("Number of Reviews: " + numReviews);
        System.out.println("Status: " + status);
        System.out.println("Author: " + author);
        System.out.println("Number of Pages: " + numPages);
        System.out.println("Max number of days for borrowing: " + maxBorrowDays);
    }
}