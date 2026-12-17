class LibraryManagementSystem {
    String isbn;
    String title;
    String author;

    static int totalBooks = 0;

    static {
        System.out.println("Library Management System is Ready");
    }

    LibraryManagementSystem(String i, String t, String a) {
        isbn = i;
        title = t;
        author = a;
        totalBooks++;
    }

    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    static void displayTotalBooks() {
        System.out.println("Total Books: " + totalBooks);
    }

    public static void main(String[] args) {
        LibraryManagementSystem b1 =
            new LibraryManagementSystem("ISBN101", "Java", "James");
        LibraryManagementSystem b2 =
            new LibraryManagementSystem("ISBN102", "Python", "Guido");
        LibraryManagementSystem b3 =
            new LibraryManagementSystem("ISBN103", "C Programming", "Dennis");

        b1.display();
        b2.display();
        b3.display();

        displayTotalBooks();
    }
}