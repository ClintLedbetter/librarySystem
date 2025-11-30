package librarySystem;

import java.util.ArrayList;
import java.util.List;

public class Inventory {

    // Main inventory: books that are available
    private List<Book> mainInventory;

    // Lending inventory: books that are currently borrowed
    private List<Book> lendingInventory;

    public Inventory() {
        mainInventory = new ArrayList<>();
        lendingInventory = new ArrayList<>();
    }

    // MUST MATCH: addBook(int, String, String, String, int)
    public void addBook(int id, String title, String author, String isbn, int pages) {
        // Check for unique ID in both inventories
        if (findBookByIdInList(mainInventory, id) != null ||
            findBookByIdInList(lendingInventory, id) != null) {
            System.out.println("A book with this ID already exists. Book NOT added.");
            return;
        }

        Book book = new Book(id, title, author, isbn, pages);
        mainInventory.add(book);
        System.out.println("Book added to the library.");
    }

    // MUST MATCH: borrowBook(int)
    public void borrowBook(int id) {
        Book book = findBookByIdInList(mainInventory, id);

        if (book == null) {
            Book borrowed = findBookByIdInList(lendingInventory, id);
            if (borrowed != null) {
                System.out.println("This book is already borrowed.");
            } else {
                System.out.println("Book not found in the library.");
            }
            return;
        }

        mainInventory.remove(book);
        lendingInventory.add(book);
        System.out.println("Book successfully borrowed.");
    }

    // MUST MATCH: returnBook(int)
    public void returnBook(int id) {
        Book book = findBookByIdInList(lendingInventory, id);

        if (book == null) {
            System.out.println("This book is not currently borrowed. Cannot return.");
            return;
        }

        lendingInventory.remove(book);
        mainInventory.add(book);
        System.out.println("Book successfully returned.");
    }

    // MUST MATCH: printAll()
    public void printAll() {
        if (mainInventory.isEmpty()) {
            System.out.println("No books available in the library.");
            return;
        }

        System.out.println("Books currently available in the library:");
        for (Book book : mainInventory) {
            book.printBookInfo();
        }
    }

    // MUST MATCH: searchByTitle(String)
    public List<Book> searchByTitle(String title) {
        List<Book> matches = new ArrayList<>();
        String search = title.toLowerCase();

        for (Book book : mainInventory) {
            if (book.getTitle() != null &&
                book.getTitle().toLowerCase().contains(search)) {
                matches.add(book);
            }
        }

        return matches;
    }

    // Optional helpers
    public int getMainInventoryCount() {
        return mainInventory.size();
    }

    public int getLendingInventoryCount() {
        return lendingInventory.size();
    }

    // Private helper
    private Book findBookByIdInList(List<Book> list, int id) {
        for (Book book : list) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }
    
    
    public boolean idExists(int id) {
		return findBookByIdInList(mainInventory, id) != null ||
			   findBookByIdInList(lendingInventory, id) != null;
	}
}