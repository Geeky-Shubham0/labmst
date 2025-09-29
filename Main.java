
import java.util.Scanner;

class Book {
    int itemId, titleCode;
    boolean available;
    Book(int itemId, int titleCode, boolean available) {
        this.itemId = itemId;
        this.titleCode = titleCode;
        this.available = available;
    }
    void checkOut() {
        if (available) {
            available = false;
            System.out.println("Book Checked Out Successfully.");
        } else {
            System.out.println("Already checked out.");
        }
    }
    void returnBook() {
        if (!available) {
            available = true;
            System.out.println("Book Returned Successfully.");
        } else {
            System.out.println("Already available.");
        }
    }
    void displayDetails() {
        System.out.println("Book ID: " + itemId);
        System.out.println("Title Code: " + titleCode);
        System.out.println("Available: " + available);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Book book = new Book(sc.nextInt(), sc.nextInt(), sc.nextInt() == 1);
        while (sc.hasNextInt()) {
            switch (sc.nextInt()) {
                case 1: book.checkOut(); break;
                case 2: book.returnBook(); break;
                case 3: book.displayDetails(); break;
                default: System.out.println("Invalid operation.");
            }
        }
        sc.close();
    }
}
