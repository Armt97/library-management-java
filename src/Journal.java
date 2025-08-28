// Class to represent a Journal item in the library
public class Journal extends LibraryItem {
    private int volume; // Volume number of the journal
    private int number; // Issue number of the journal

    // Constructor for Journal
    public Journal(int id, String title, int year, int volume, int number) {
        super(id, title, year, 14); // Call parent constructor with max 14 borrow days for Journals
        this.volume = volume;
        this.number = number;
    }

    // Override method to display detailed information about the journal
    @Override
    public void displayDetails() {
        System.out.println("Selected item is:");
        System.out.println("Type: Journal");
        System.out.println("Title: " + title);
        System.out.println("ID: " + id);
        System.out.println("Year: " + year);
        System.out.println("Average Rating: " + averageRating);
        System.out.println("Number of Reviews: " + numReviews);
        System.out.println("Status: " + status);
        System.out.println("Volume: " + volume);
        System.out.println("Number: " + number);
        System.out.println("Max number of days for borrowing: " + maxBorrowDays);
    }
}