
class LibraryItem {
    int id, year;
    String title;
    static int count = 0;

    LibraryItem() {
        count++;
        id = 0;
        title = "Unknown";
        year = 0;
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    double lateFee(int days) {
        return 0;
    }
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book() {
        super();
        author = "Unknown";
        pages = 0;
    }

    Book(int id, String title, int year,
         String author, int pages) {
        super(id, title, year);
        this.author = author;
        this.pages = pages;
    }

    Book(Book b) {
        super(b.id, b.title, b.year);
        author = b.author;
        pages = b.pages;
    }

    double lateFee(int days) {
        return days * 2;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean restricted) {
        super(id, title, year, author, pages);
        this.edition = edition;
        this.isRestricted = restricted;
    }

    double lateFee(int days) {
        return -1;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {
        super(id, title, year);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    Magazine(Magazine m) {
        super(m.id, m.title, m.year);
        issueNumber = m.issueNumber;
        publisher = m.publisher;
    }

    double lateFee(int days) {
        return days * 1;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }
}

public class Library {
    public static void main(String[] args) {

        LibraryItem items[] = {
            new Book(101, "Java", 2024, "James", 300),
            new ReferenceBook(102, "Science", 2023,
                              "Ravi", 500, 2, true),
            new Magazine(103, "Tech", 2025, 10, "ABC"),
            new Book()
        };

        // Duplicate an existing book
        Book b = new Book((Book) items[0]);

        System.out.println("===== LIBRARY DETAILS =====");

        for (LibraryItem item : items) {
            item.display();

            double fee = item.lateFee(5);

            if (fee == -1)
                System.out.println("Cannot be borrowed");
            else
                System.out.println("Late Fee: Rs." + fee);

            System.out.println();
        }

        System.out.println("Duplicate Book:");
        b.display();
        System.out.println("Late Fee: Rs." + b.lateFee(5));

        System.out.println("\nTotal Library Items: " +
                           LibraryItem.count);
    }
}
