package librarySystem;

import java.util.List;
import java.util.Scanner;

public class LibraryApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Inventory inventory = new Inventory();

        boolean running = true;

        while (running) {
            printMenu();

            int choice = readInt(scanner, "Choose option number 1 - 6 from the main menu: ");

            switch (choice) {
                case 1:
                    handleAddBook(scanner, inventory);
                    break;
                case 2:
                    handleBorrowBook(scanner, inventory);
                    break;
                case 3:
                    handleReturnBook(scanner, inventory);
                    break;
                case 4:
                    handleSearchByTitle(scanner, inventory);
                    break;
                case 5:
                    inventory.printAll();
                    break;
                case 6:
                    System.out.println("Exiting the program. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose a number 1 - 6.");
                    break;
            }

            System.out.println(); // Blank line between operations
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("========= Basic Library System =========");
        System.out.println("   Main Menu:");
        System.out.println("1. Add Book");
        System.out.println("2. Borrow Book");
        System.out.println("3. Return Book");
        System.out.println("4. Search by Title");
        System.out.println("5. Print All Books");
        System.out.println("6. Exit");
        System.out.println("========================================");
    }

    // Handles adding a book (prompts user, calls inventory.addBook)
    private static void handleAddBook(Scanner scanner, Inventory inventory) {
        System.out.println("---- Add Book ----");
        int id = readInt(scanner, "Enter book ID (integer): ");
        
        // Check for unique ID before proceeding
        if(inventory.idExists(id)) {
			System.out.println("A book with this ID already exists. Book NOT added.");
			return; // early return back to menu
		}

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter author: ");
        String author = scanner.nextLine();

        System.out.print("Enter ISBN number: ");
        String isbn = scanner.nextLine();

        int pages = readInt(scanner, "Enter number of pages: ");

        inventory.addBook(id, title, author, isbn, pages);
    }

    // Handles borrowing a book
    private static void handleBorrowBook(Scanner scanner, Inventory inventory) {
        System.out.println("---- Borrow Book ----");
        int id = readInt(scanner, "Enter book ID to borrow: ");
        inventory.borrowBook(id);
    }

    // Handles returning a book
    private static void handleReturnBook(Scanner scanner, Inventory inventory) {
        System.out.println("---- Return Book ----");
        int id = readInt(scanner, "Enter book ID to return: ");
        inventory.returnBook(id);
    }

    // Handles searching by title
    private static void handleSearchByTitle(Scanner scanner, Inventory inventory) {
        System.out.println("---- Search by Title ----");
        System.out.print("Enter full or partial title: ");
        String title = scanner.nextLine();

        List<Book> results = inventory.searchByTitle(title);

        if (results.isEmpty()) {
            System.out.println("No matching book found.");
        } else {
            System.out.println("Matching books:");
            for (Book book : results) {
                book.printBookInfo();   // uses Book's method directly
            }
        }
    }

    /**
     * Reads an integer from the user using a try...catch for exception handling.
     */
    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            System.out.flush();
            
            String input = scanner.nextLine();
            
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter an integer.");
            }
        }
    }
}