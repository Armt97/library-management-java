import java.util.Comparator;

// Comparator class to sort LibraryItems by average rating, then by ID
public class RatingComparator implements Comparator<LibraryItem> {

    // Override compare method to define custom sorting logic
    @Override
    public int compare(LibraryItem a, LibraryItem b) {
        if (Double.compare(b.averageRating, a.averageRating) != 0) {
            return Double.compare(b.averageRating, a.averageRating); // Higher average rating comes first
        }
        return Integer.compare(a.id, b.id); // If same rating, lower ID comes first
    }
}