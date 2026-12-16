
import java.util.ArrayList;

// Parent class
class LibraryItem {
    int id;
    String title;
    int year;

    static int totalItems = 0;

    // Default constructor
    LibraryItem() {
        id = 0;
        title = "Not Assigned";
        year = 0;
        totalItems++;
        System.out.println("LibraryItem default constructor");
    }

    // Parameterized constructor
    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        totalItems++;
        System.out.println("LibraryItem parameterized constructor");
    }

    // Copy constructor
    LibraryItem(LibraryItem item) {
        this.id = item.id;
        this.title = item.title;
        this.year = item.year;
        totalItems++;
        System.out.println("LibraryItem copy constructor");
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double calculateLateFee(int days) {
        return 0;
    }
}

// Book class
class Book extends LibraryItem {
    String author;
    int pages;

    // Default constructor
    Book() {
        super();
        author = "Not Assigned";
        pages = 0;
        System.out.println("Book default constructor");
    }

    // Parameterized constructor
    Book(int id, String title, int year,
         String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
        System.out.println("Book parameterized constructor");
    }

    // Copy constructor
    Book(Book b) {
        super(b);
        author = b.author;
        pages = b.pages;
        System.out.println("Book copy constructor");
    }

    @Override
    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    @Override
    double calculateLateFee(int days) {
        return days * 2;
    }
}

// ReferenceBook class
class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean isRestricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = isRestricted;
        System.out.println("ReferenceBook constructor");
    }

    // Copy constructor
    ReferenceBook(ReferenceBook r) {
        super(r);
        edition = r.edition;
        isRestricted = r.isRestricted;
        System.out.println("ReferenceBook copy constructor");
    }

    @Override
    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    @Override
    double calculateLateFee(int days) {
        return 0; // Cannot be borrowed
    }
}

// Magazine class
class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    // Default constructor
    Magazine() {
        super();
        issueNumber = 0;
        publisher = "Not Assigned";
        System.out.println("Magazine default constructor");
    }

    // Parameterized constructor
    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
        System.out.println("Magazine parameterized constructor");
    }

    // Copy constructor
    Magazine(Magazine m) {
        super(m);
        issueNumber = m.issueNumber;
        publisher = m.publisher;
        System.out.println("Magazine copy constructor");
    }

    @Override
    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    @Override
    double calculateLateFee(int days) {
        return days * 1;
    }
}

// Main class
public class LibraryManagement {
    public static void main(String[] args) {

        ArrayList<LibraryItem> items = new ArrayList<>();

        // Full details
        Book b1 = new Book(
            101, "Java Programming", 2024,
            "James Gosling", 500
        );

        // Placeholder object
        Magazine m1 = new Magazine();

        // Reference book
        ReferenceBook r1 = new ReferenceBook(
            102, "Computer Science Encyclopedia", 2023,
            "John Smith", 800, 2, true
        );

        // Duplicate existing records
        Book b2 = new Book(b1);
        Magazine m2 = new Magazine(
            103, "Science Today", 2025, 15, "ABC Publications"
        );
        Magazine m3 = new Magazine(m2);

        // Mixed list
        items.add(b1);
        items.add(m1);
        items.add(r1);
        items.add(b2);
        items.add(m2);
        items.add(m3);

        // Display all items and calculate late fee
        System.out.println("\n===== LIBRARY CATALOGUE =====");

        for (LibraryItem item : items) {
            System.out.println("\n----------------------");
            item.display();

            double fee = item.calculateLateFee(5);

            if (item instanceof ReferenceBook) {
                System.out.println("Status: Cannot be borrowed");
                System.out.println("Late Fee: Rs. 0");
            } else {
                System.out.println("Late Fee for 5 days: Rs. " + fee);
            }
        }

        // Total objects created
        System.out.println("\nTotal Library Items Created: "
                           + LibraryItem.totalItems);
    }
}
