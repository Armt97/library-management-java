import java.io.*;
import java.util.*;

// Class to manage the library collection
public class Library {
    private ArrayList<LibraryItem> items = new ArrayList<>(); // List to store library items

    // Load items from a text file and add to the library
    public void loadItemsFromFile(String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) { // Read each line
                String[] data = line.split(",");
                String type = data[0].trim();
                int id = Integer.parseInt(data[1].trim());
                String title = data[2].trim();
                int year = Integer.parseInt(data[3].trim());

                // Create appropriate object based on type
                switch (type.toLowerCase()) {
                    case "book":
                        String author = data[4].trim();
                        int pages = Integer.parseInt(data[5].trim());
                        items.add(new Book(id, title, year, author, pages));
                        break;
                    case "movie":
                        String director = data[4].trim();
                        items.add(new Movie(id, title, year, director));
                        break;
                    case "journal":
                        int volume = Integer.parseInt(data[4].trim());
                        int number = Integer.parseInt(data[5].trim());
                        items.add(new Journal(id, title, year, volume, number));
                        break;
                }
            }
        } catch (IOException e) { // Handle file reading errors
            System.out.println("Error reading library file: " + e.getMessage());
        }
    }

    // Get all library items
    public ArrayList<LibraryItem> getItems() {
        return items;
    }

    // List all items with only ID, Type, and Title
    public void listAllItemsBasic() {
        for (LibraryItem item : items) {
            System.out.printf("ID: %-6d Type: %-10s Title: %s\n", item.id, item.getClass().getSimpleName(), item.title);
        }
    }

    // Sort items by average rating, then by ID
    public void sortByRatingThenId() {
        Collections.sort(items, new RatingComparator());
        System.out.println("\nLists of all items in the library:\n");
        for (LibraryItem item : items) {
            System.out.printf(
                    "Average rating: %-5.2f Number of reviewers: %-3d ID: %-5d Type: %-10s Title: %s\n",
                    item.averageRating, item.numReviews, item.id, item.getClass().getSimpleName(), item.title
            );
        }
    }

    // Search items by keyword in ID or title
    public ArrayList<LibraryItem> searchItems(String keyword) {
        ArrayList<LibraryItem> results = new ArrayList<>();
        keyword = keyword.toLowerCase(); // Convert search to lowercase

        for (LibraryItem item : items) {
            if (String.valueOf(item.id).contains(keyword) || item.title.toLowerCase().contains(keyword)) {
                results.add(item); // Add matching items to results
            }
        }
        return results;
    }

    // Borrow a library item
    public void borrowItem(LibraryItem item) {
        if (item.isAvailable()) {
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.DAY_OF_YEAR, item.maxBorrowDays); // Calculate due date
            Date dueDate = cal.getTime();
            item.setDueDate(dueDate);
            item.borrowItem(); // Update status to "on loan"
            System.out.println("This item's due date is " + item.getFormattedDueDate());
        } else {
            System.out.println("Item is already on loan.");
        }
    }

    // Return a borrowed item
    public void returnItem(LibraryItem item) {
        if (!item.isAvailable()) {
            item.returnItem(); // Update status to "available"
            System.out.println("This item is returned.");
        } else {
            System.out.println("Item is not currently on loan.");
        }
    }

    // Rate an item with a score between 0 and 10
    public void rateItem(LibraryItem item, int rating) {
        if (rating >= 0 && rating <= 10) {
            item.rateItem(rating);
            System.out.println("This item's new average rating is " + item.averageRating);
        } else {
            System.out.println("Invalid rating. Please enter a value between 0 and 10.");
        }
    }
}