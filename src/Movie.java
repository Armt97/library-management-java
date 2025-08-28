// Class to represent a Movie item in the library
public class Movie extends LibraryItem {
    private String director; // Director of the movie

    // Constructor for Movie
    public Movie(int id, String title, int year, String director) {
        super(id, title, year, 7); // Call parent constructor with max 7 borrow days for Movies
        this.director = director;
    }

    // Override method to display detailed information about the movie
    @Override
    public void displayDetails() {
        System.out.println("Selected item is:");
        System.out.println("Type: Movie");
        System.out.println("Title: " + title);
        System.out.println("ID: " + id);
        System.out.println("Year: " + year);
        System.out.println("Average Rating: " + averageRating);
        System.out.println("Number of Reviews: " + numReviews);
        System.out.println("Status: " + status);
        System.out.println("Director: " + director);
        System.out.println("Max number of days for borrowing: " + maxBorrowDays);
    }
}