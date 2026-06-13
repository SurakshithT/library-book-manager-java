import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Book {
    private final int id;
    private final String title;
    private final String author;
    private boolean issued;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    int getId() { return id; }
    String getTitle() { return title; }
    boolean isIssued() { return issued; }
    void issue() { issued = true; }
    void returned() { issued = false; }

    @Override
    public String toString() {
        return id + " | " + title + " | " + author + " | " + (issued ? "Issued" : "Available");
    }
}

public class LibraryBookManager {
    private static final List<Book> books = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);
    private static int nextId = 1;

    public static void main(String[] args) {
        seedBooks();
        while (true) {
            System.out.println("\n1. Add Book  2. List Books  3. Search  4. Issue  5. Return  6. Exit");
            System.out.print("Choose: ");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> addBook();
                case 2 -> listBooks();
                case 3 -> searchBook();
                case 4 -> changeIssueStatus(true);
                case 5 -> changeIssueStatus(false);
                case 6 -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void seedBooks() {
        books.add(new Book(nextId++, "Clean Code", "Robert C. Martin"));
        books.add(new Book(nextId++, "Head First Java", "Kathy Sierra"));
    }

    private static void addBook() {
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Author: ");
        String author = scanner.nextLine();
        books.add(new Book(nextId++, title, author));
        System.out.println("Book added.");
    }

    private static void listBooks() {
        books.forEach(System.out::println);
    }

    private static void searchBook() {
        System.out.print("Search title: ");
        String keyword = scanner.nextLine().toLowerCase();
        books.stream()
                .filter(book -> book.getTitle().toLowerCase().contains(keyword))
                .forEach(System.out::println);
    }

    private static void changeIssueStatus(boolean issue) {
        System.out.print("Book id: ");
        int id = Integer.parseInt(scanner.nextLine());
        for (Book book : books) {
            if (book.getId() == id) {
                if (issue && book.isIssued()) {
                    System.out.println("Book is already issued.");
                    return;
                }
                if (issue) book.issue(); else book.returned();
                System.out.println("Updated.");
                return;
            }
        }
        System.out.println("Book not found.");
    }
}
