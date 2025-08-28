import java.text.SimpleDateFormat;
import java.util.Date;

// Abstract base class for library items
public abstract class LibraryItem {
    protected int id; // Item ID
    protected String title; // Item title
    protected int year; // Year of publication
    protected double averageRating; // Average rating of the item
    protected int numReviews; // Number of reviews
    protected String status; // "available" or "on loan"
    protected int maxBorrowDays; // Maximum number of days for borrowing
    protected Date dueDate; // Due date if the item is borrowed

    // Constructor to initialize common fields
    public LibraryItem(int id, String title, int year, int maxBorrowDays) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.maxBorrowDays = maxBorrowDays;
        this.averageRating = 0.0;
        this.numReviews = 0;
        this.status = "available";
        this.dueDate = null;
    }

    // Abstract method to display item details (must be implemented by subclasses)
    public abstract void displayDetails();

    // Method to rate the item and update average rating
    public void rateItem(int rating) {
        averageRating = ((averageRating * numReviews) + rating) / (numReviews + 1);
        numReviews++;
    }

    // Method to borrow the item
    public void borrowItem() {
        this.status = "on loan";
    }

    // Method to return the item
    public void returnItem() {
        this.status = "available";
        this.dueDate = null;
    }

    // Method to check if the item is available for borrowing
    public boolean isAvailable() {
        return status.equalsIgnoreCase("available");
    }

    // Method to set the due date
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    // Method to get the due date in formatted string
    public String getFormattedDueDate() {
        if (dueDate == null) return "N/A"; // No due date if item is available
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
        return sdf.format(dueDate);
    }
}
