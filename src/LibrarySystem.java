import java.util.Scanner;
import java.util.ArrayList;

public class LibrarySystem {

    public static void displayInfo() {
        System.out.println("**************************************");
        System.out.println("Assignment 2, Semester 1 2025");
        System.out.println("Submitted by: Aroha Tawiri, 22013041");
        System.out.println("**************************************");
    }

    public static void main(String[] args) {
        displayInfo();

        Library library = new Library(); // Create a Library object
        library.loadItemsFromFile("library.txt"); // Load items from the text file

        System.out.println("List of all items in the Library:");
        library.listAllItemsBasic(); // Display all items (ID, Type, Title)

        Scanner scanner = new Scanner(System.in); // Scanner for user input

        while (true) { // Main menu loop
            System.out.println("\nEnter 'q' to quit,");
            System.out.println("or enter 's' to sort (first by average rating and then by id) and display all items,");
            System.out.println("or enter 'i' to search by ID,");
            System.out.println("or enter any other key to search by phrase in title");

            String choice = scanner.nextLine().trim(); // Read user's menu choice

            if (choice.equalsIgnoreCase("q")) { // Quit program
                System.out.println("Goodbye!");
                break;
            } else if (choice.equalsIgnoreCase("s")) { // Sort items
                library.sortByRatingThenId();
            } else if (choice.equalsIgnoreCase("i")) { // Search by ID
                boolean searchingById = true;
                while (searchingById) {
                    System.out.print("Enter ID to start search, or enter 'b' to go back to choose search method: ");
                    String idInput = scanner.nextLine().trim();

                    if (idInput.equalsIgnoreCase("b")) { // Go back to main menu
                        break;
                    }

                    ArrayList<LibraryItem> results = library.searchItems(idInput); // Search for items
                    boolean found = false;

                    for (LibraryItem item : results) { // Loop through search results
                        if (String.valueOf(item.id).equals(idInput)) { // If matching ID found
                            System.out.println("\nID: " + item.id + "    Type: " + item.getClass().getSimpleName() + "    Title: " + item.title);
                            found = true;

                            System.out.print("\nEnter 'i' to search another item by ID, or enter any other key to select this item: ");
                            String nextChoice = scanner.nextLine().trim();

                            if (!nextChoice.equalsIgnoreCase("i")) { // Select item
                                boolean inItemMenu = true;
                                while (inItemMenu) { // Borrow/Return/Rate menu
                                    System.out.println();
                                    item.displayDetails(); // Display item details

                                    if (item.isAvailable()) { // Item is available
                                        System.out.println("\nEnter 'b' to borrow this item, enter 'a' to rate this item, or enter any other key to restart");
                                        String action = scanner.nextLine().trim();

                                        if (action.equalsIgnoreCase("b")) { // Borrow item
                                            library.borrowItem(item);
                                        } else if (action.equalsIgnoreCase("a")) { // Rate item
                                            System.out.print("Enter a rating (0-10): ");
                                            try {
                                                int rating = Integer.parseInt(scanner.nextLine().trim());
                                                library.rateItem(item, rating);
                                            } catch (NumberFormatException e) {
                                                System.out.println("Invalid rating entered");
                                            }
                                        } else { // Restart to main menu
                                            inItemMenu = false;
                                            searchingById = false;
                                        }
                                    } else { // Item is currently on loan
                                        System.out.println("\nEnter 'r' to return this item, enter 'a' to rate this item, or enter any other key to restart");
                                        String action = scanner.nextLine().trim();

                                        if (action.equalsIgnoreCase("r")) { // Return item
                                            library.returnItem(item);
                                        } else if (action.equalsIgnoreCase("a")) { // Rate item
                                            System.out.print("Enter a rating (0-10): ");
                                            try {
                                                int rating = Integer.parseInt(scanner.nextLine().trim());
                                                library.rateItem(item, rating);
                                            } catch (NumberFormatException e) {
                                                System.out.println("Invalid rating entered");
                                            }
                                        } else { // Restart to main menu
                                            inItemMenu = false;
                                            searchingById = false;
                                        }
                                    }
                                }
                            }
                            break;
                        }
                    }
                    if (!found) { // If no matching item found
                        System.out.println("No item found with ID " + idInput);
                    }
                }
            } else { // Title search
                boolean searchingByTitle = true;
                while (searchingByTitle) {
                    System.out.print("Enter phrase in title to start search, or enter 'b' to go back to choose search method: ");
                    String keyword = scanner.nextLine().trim();

                    if (keyword.equalsIgnoreCase("b")) { // Go back to main menu
                        break;
                    }

                    ArrayList<LibraryItem> results = library.searchItems(keyword); // Search for items by title

                    if (results.isEmpty()) { // No matching items
                        System.out.println("No items found matching your search");
                    } else {
                        System.out.println("\nSearch Results:");
                        for (int i = 0; i < results.size(); i++) { // Display results
                            LibraryItem item = results.get(i);
                            System.out.println("* " + (i + 1) + ": ");
                            System.out.println("ID: " + item.id + "    Type: " + item.getClass().getSimpleName() + "    Title: " + item.title);
                        }

                        System.out.print("\nEnter item number to select item, or any other key to continue searching: ");
                        String input = scanner.nextLine().trim();

                        try {
                            int selected = Integer.parseInt(input);
                            if (selected >= 1 && selected <= results.size()) { // If valid item selected
                                LibraryItem selectedItem = results.get(selected - 1);

                                boolean inItemMenu = true;
                                while (inItemMenu) { // Borrow/Return/Rate menu
                                    System.out.println();
                                    selectedItem.displayDetails(); // Display selected item details

                                    if (selectedItem.isAvailable()) { // Item is available
                                        System.out.println("\nEnter 'b' to borrow the item, enter 'a' to rate the item, or enter any other key to restart");
                                        String action = scanner.nextLine().trim();

                                        if (action.equalsIgnoreCase("b")) { // Borrow item
                                            library.borrowItem(selectedItem);
                                        } else if (action.equalsIgnoreCase("a")) { // Rate item
                                            System.out.print("Enter a rating (0-10): ");
                                            try {
                                                int rating = Integer.parseInt(scanner.nextLine().trim());
                                                library.rateItem(selectedItem, rating);
                                            } catch (NumberFormatException e) {
                                                System.out.println("Invalid rating entered");
                                            }
                                        } else { // Restart to main menu
                                            inItemMenu = false;
                                            searchingByTitle = false;
                                        }
                                    } else { // Item is on loan
                                        System.out.println("\nEnter 'r' to return the item, enter 'a' to rate the item, or enter any other key to restart");
                                        String action = scanner.nextLine().trim();

                                        if (action.equalsIgnoreCase("r")) { // Return item
                                            library.returnItem(selectedItem);
                                        } else if (action.equalsIgnoreCase("a")) { // Rate item
                                            System.out.print("Enter a rating (0-10): ");
                                            try {
                                                int rating = Integer.parseInt(scanner.nextLine().trim());
                                                library.rateItem(selectedItem, rating);
                                            } catch (NumberFormatException e) {
                                                System.out.println("Invalid rating entered");
                                            }
                                        } else { // Restart to main menu
                                            inItemMenu = false;
                                            searchingByTitle = false;
                                        }
                                    }
                                }
                            } else { // Invalid selection
                                System.out.println("Invalid selection. Continuing search...");
                            }
                        } catch (NumberFormatException e) { // Not a number entered
                            System.out.println("Continuing search...");
                        }
                    }
                }
            }
        }
    }
}
