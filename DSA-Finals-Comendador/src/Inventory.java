import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Inventory {
    // LinkedList to store Book objects (inventory)
    private static LinkedList<Book> inventory = new LinkedList<>();

    // Queue to store customer orders (book titles)
    private static Queue<String> orderQueue = new LinkedList<>();

    // Method to add a new book to the inventory
    public static void addBook(Scanner scan) {
        System.out.print("Enter book title: ");
        String title = scan.nextLine();
        System.out.print("Enter book author: ");
        String author = scan.nextLine();
        System.out.print("Enter book ISBN: ");
        String isbn = scan.nextLine();
        System.out.print("Enter book price: ");
        double price = scan.nextDouble();
        scan.nextLine(); // Consume newline

        Book newBook = new Book(title, author, isbn, price);
        inventory.add(newBook);
        System.out.println("Book added successfully!");
    }

    // Method to display all books in the inventory
    public static void displayAllBooks() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
        } else {
            System.out.println("--- All Books in Inventory ---");
            for (Book book : inventory) {
                System.out.println(book);
            }
            System.out.println("-----------------------------");
        }
    }

    // Method to sort books by title using Bubble Sort
    public static void sortBooksByTitle() {
        if (inventory.isEmpty()) {
            System.out.println("No books to sort.");
            return;
        }
        System.out.println("Sorting books by title...");
        // Convert LinkedList to array for easier sorting
        Book[] booksArray = inventory.toArray(new Book[0]);
        int n = booksArray.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (booksArray[j].getTitle().compareToIgnoreCase(booksArray[j + 1].getTitle()) > 0) {
                    // Swap
                    Book temp = booksArray[j];
                    booksArray[j] = booksArray[j + 1];
                    booksArray[j + 1] = temp;
                }
            }
        }
        // Clear and refill the LinkedList with sorted array
        inventory.clear();
        for (Book book : booksArray) {
            inventory.add(book);
        }
        System.out.println("Books sorted successfully!");
    }

    // Method to search for a book by title using Linear Search
    public static void searchBookByTitle(Scanner scan) {
        System.out.print("Enter the title of the book to search for: ");
        String searchTitle = scan.nextLine();
        boolean found = false;
        for (Book book : inventory) {
            if (book.getTitle().equalsIgnoreCase(searchTitle)) {
                System.out.println("Book found:");
                System.out.println(book);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Book not found.");
        }
    }

    // Method to add an order to the queue
    public static void addOrderToQueue(Scanner scan) {
        System.out.print("Enter the title of the book to order: ");
        String orderTitle = scan.nextLine();
        orderQueue.add(orderTitle);
        System.out.println("Order for \"" + orderTitle + "\" has been added to the queue.");
    }

    // Method to process the next order from the queue
    public static void processNextOrder() {
        if (orderQueue.isEmpty()) {
            System.out.println("No orders in the queue.");
        } else {
            String processedOrder = orderQueue.poll();
            System.out.println("Processing next order...");
            System.out.println("Processed order for: " + processedOrder);
        }
    }

    // Main method with menu-driven interface
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to the Bookstore Inventory Management System!");

        while (running) {
            System.out.println("\nPlease choose an option:");
            System.out.println("1. Add a new book");
            System.out.println("2. Display all books");
            System.out.println("3. Sort books by title");
            System.out.println("4. Search for a book by title");
            System.out.println("5. Add a customer order to the queue");
            System.out.println("6. Process the next customer order");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            int choice = scan.nextInt();
            scan.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addBook(scan);
                    break;
                case 2:
                    displayAllBooks();
                    break;
                case 3:
                    sortBooksByTitle();
                    break;
                case 4:
                    searchBookByTitle(scan);
                    break;
                case 5:
                    addOrderToQueue(scan);
                    break;
                case 6:
                    processNextOrder();
                    break;
                case 7:
                    running = false;
                    System.out.println("Thank you for using the Bookstore Inventory Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scan.close();
    }
}