
import java.util.*;

class Library {

    ArrayList<String> books = new ArrayList<>();
    HashMap<Integer, String> bookMap = new HashMap<>();

    // Add book
    void addBook(int id, String name) {

        books.add(name);
        bookMap.put(id, name);

        System.out.println("Book added successfully!");
    }

    // Display books
    void displayBooks() {

        System.out.println("\nLibrary Books:");

        for (Map.Entry<Integer, String> entry :
                bookMap.entrySet()) {

            System.out.println("Book ID: " + entry.getKey()
                    + " Book Name: " + entry.getValue());
        }
    }

    // Search book
    void searchBook(int id) {

        if (bookMap.containsKey(id)) {

            System.out.println("Book Found: "
                    + bookMap.get(id));

        } else {

            System.out.println("Book not found!");
        }
    }

    // Update book
    void updateBook(int id, String newName) {

        if (bookMap.containsKey(id)) {

            String oldName = bookMap.put(id, newName);

            books.remove(oldName);
            books.add(newName);

            System.out.println("Book updated successfully!");

        } else {

            System.out.println("Book not found!");
        }
    }

    // Delete book
    void deleteBook(int id) {

        if (bookMap.containsKey(id)) {

            String name = bookMap.remove(id);
            books.remove(name);

            System.out.println("Book deleted successfully!");

        } else {

            System.out.println("Book not found!");
        }
    }
}

class LibraryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library l = new Library();

        int choice, id;
        String name;

        do {

            System.out.println("\n--- LIBRARY MANAGEMENT ---");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter Book Name: ");
                    name = sc.nextLine();
                    name = sc.nextLine();

                    l.addBook(id, name);
                    break;

                case 2:

                    l.displayBooks();
                    break;

                case 3:

                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();

                    l.searchBook(id);
                    break;

                case 4:

                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();

                    System.out.print("Enter New Book Name: ");
                    name = sc.nextLine();
                    name = sc.nextLine();

                    l.updateBook(id, name);
                    break;

                case 5:

                    System.out.print("Enter Book ID: ");
                    id = sc.nextInt();

                    l.deleteBook(id);
                    break;

                case 6:

                    System.out.println("Thank you!");
                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
