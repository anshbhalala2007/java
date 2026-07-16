import java.util.*;

// -------------------- Interfaces --------------------
interface Borrowable {
    void borrowItem(String borrowerName) throws ItemAlreadyBorrowedException;
    void returnItem();
    double calculateLateFee();
}

interface Searchable {
    boolean matchesId(int id);
    void displayDetails();
}

// -------------------- Custom Exceptions --------------------
class ItemNotFoundException extends Exception {
    public ItemNotFoundException(String message) {
        super(message);
    }
}

class ItemAlreadyBorrowedException extends Exception {
    public ItemAlreadyBorrowedException(String message) {
        super(message);
    }
}

// -------------------- Base Class --------------------
abstract class LibraryItem implements Borrowable, Searchable {
    private int itemId;
    private String title;
    private String genre;
    protected double basePrice;
    private boolean isBorrowed;
    private int borrowedDays;
    private static int itemCount = 0;

    public LibraryItem(String title, int itemId, String genre, double basePrice) {
        this.title = title;
        this.itemId = itemId;
        this.genre = genre;
        this.basePrice = basePrice;
        this.isBorrowed = false;
        this.borrowedDays = 0;
        itemCount++;
    }

    @Override
    public void borrowItem(String borrowerName) throws ItemAlreadyBorrowedException {
        if (isBorrowed) {
            throw new ItemAlreadyBorrowedException("Item already borrowed!");
        }
        isBorrowed = true;
        System.out.println(title + " borrowed by " + borrowerName);
    }

    @Override
    public void returnItem() {
        isBorrowed = false;
        System.out.println(title + " returned successfully.");
    }

    @Override
    public boolean matchesId(int id) {
        return this.itemId == id;
    }

    @Override
    public void displayDetails() {
        System.out.println("ID: " + itemId + ", Title: " + title + ", Genre: " + genre +
                ", Price: ₹" + basePrice + ", Borrowed: " + isBorrowed);
    }

    public int getItemId() {
        return itemId;
    }

    public String getGenre() {
        return genre;
    }

    public void setBorrowedDays(int days) {
        this.borrowedDays = days;
    }

    protected int getBorrowedDays() {
        return borrowedDays;
    }

    public static int getItemCount() {
        return itemCount;
    }
}

// -------------------- Book Class --------------------
class Book extends LibraryItem {
    private String author;
    private int pages;

    public Book(String title, int itemId, String genre, double basePrice, String author, int pages) {
        super(title, itemId, genre, basePrice);
        this.author = author;
        this.pages = pages;
    }

    @Override
    public double calculateLateFee() {
        int overdueDays = getBorrowedDays() - 14;
        return overdueDays > 0 ? overdueDays * 10 : 0;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Author: " + author + ", Pages: " + pages);
    }
}

// -------------------- Magazine Class --------------------
class Magazine extends LibraryItem {
    private String issueDate;
    private int issueNumber;

    public Magazine(String title, int itemId, String genre, double basePrice, String issueDate, int issueNumber) {
        super(title, itemId, genre, basePrice);
        this.issueDate = issueDate;
        this.issueNumber = issueNumber;
    }

    @Override
    public double calculateLateFee() {
        int overdueDays = getBorrowedDays() - 14;
        return overdueDays > 0 ? overdueDays * 5 : 0;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Issue Date: " + issueDate + ", Issue Number: " + issueNumber);
    }
}

// -------------------- Library System --------------------
public class LibrarySystem {
    private ArrayList<LibraryItem> items = new ArrayList<>();
    private HashSet<String> genres = new HashSet<>();
    private Scanner sc = new Scanner(System.in);

    public void addItem() {
        System.out.println("Add Item: 1.Book  2.Magazine");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Title: ");
        String title = sc.nextLine();
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Genre: ");
        String genre = sc.nextLine();
        System.out.print("Enter Base Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        genres.add(genre);

        if (choice == 1) {
            System.out.print("Enter Author: ");
            String author = sc.nextLine();
            System.out.print("Enter Pages: ");
            int pages = sc.nextInt();
            items.add(new Book(title, id, genre, price, author, pages));
        } else {
            System.out.print("Enter Issue Date: ");
            String issueDate = sc.nextLine();
            System.out.print("Enter Issue Number: ");
            int issueNumber = sc.nextInt();
            items.add(new Magazine(title, id, genre, price, issueDate, issueNumber));
        }
        System.out.println("Item added successfully!");
    }

    public void displayAllItems() {
        System.out.println("---- Library Items ----");
        for (LibraryItem item : items) {
            item.displayDetails();
            System.out.println("-----------------------");
        }
        System.out.println("Total Inventory Value: " + calculateTotalValue());
        System.out.println("Unique Genres: " + genres);
    }

    private double calculateTotalValue() {
        double total = 0;
        for (LibraryItem item : items) {
            total += item.basePrice;
        }
        return total;
    }

    public void searchItemById(int id) throws ItemNotFoundException {
        for (LibraryItem item : items) {
            if (item.matchesId(id)) {
                item.displayDetails();
                return;
            }
        }
        throw new ItemNotFoundException("Item with ID " + id + " not found!");
    }

    public void borrowItem(int id) throws ItemNotFoundException, ItemAlreadyBorrowedException {
        for (LibraryItem item : items) {
            if (item.matchesId(id)) {
                System.out.print("Enter Borrower Name: ");
                String name = sc.nextLine();
                item.borrowItem(name);
                System.out.print("Enter Borrowed Days: ");
                int days = sc.nextInt();
                sc.nextLine();
                item.setBorrowedDays(days);
                return;
            }
        }
        throw new ItemNotFoundException("Item with ID " + id + " not found!");
    }

    public void returnItem(int id) throws ItemNotFoundException {
        for (LibraryItem item : items) {
            if (item.matchesId(id)) {
                item.returnItem();
                System.out.println("Late Fee: ₹" + item.calculateLateFee());
                return;
            }
        }
        throw new ItemNotFoundException("Item with ID " + id + " not found!");
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Add Item");
            System.out.println("2. Display All Items");
            System.out.println("3. Search Item by ID");
            System.out.println("4. Borrow Item");
            System.out.println("5. Return Item");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1: addItem(); break;
                    case 2: displayAllItems(); break;
                    case 3:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        searchItemById(id);
                        break;
                    case 4:
                        System.out.print("Enter ID: ");
                        id = sc.nextInt();
                        sc.nextLine();
                        borrowItem(id);
                        break;
                    case 5:
                        System.out.print("Enter ID: ");
                        id = sc.nextInt();
                        sc.nextLine();
                        returnItem(id);
                        break;
                    case 6: System.out.println("Exiting..."); return;
                    default: System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        LibrarySystem system = new LibrarySystem();
        system.showMenu();
    }
}