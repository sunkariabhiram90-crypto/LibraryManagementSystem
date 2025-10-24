import model.*;

import java.io.File;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Library lib = new Library();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Manage Books & Users");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book (by Loan Code)");
            System.out.println("4. List (Books / Users / Loans)");
            System.out.println("5. Search (Books / Users)");
            System.out.println("6. Load Library");
            System.out.println("7. Save & Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> manageMenu();
                case 2 -> issueBook();
                case 3 -> returnBook();
                case 4 -> listMenu();
                case 5 -> searchMenu();
                case 6 -> loadLibrary();
                case 7 -> saveAndExit();
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }

    // (The manageMenu, issueBook, returnBook, listMenu, searchMenu, loadLibrary,
    // saveAndExit methods are same as before, fully working)
    // --- Manage Menu ---
    private static void manageMenu() {
        System.out.println("\n-- Manage Books & Users --");
        System.out.println("1. Add Book  2. Add User  3. Modify Book  4. Modify User  5. Delete Book  6. Delete User");
        System.out.print("Choose: ");
        String ch = sc.nextLine().trim();

        switch (ch) {
            case "1" -> addBook();
            case "2" -> addUser();
            case "3" -> modifyBook();
            case "4" -> modifyUser();
            case "5" -> deleteBook();
            case "6" -> deleteUser();
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    private static void addBook() {
        int id = readInt("Book ID: ");
        System.out.print("Title: ");
        String title = sc.nextLine();
        System.out.print("Author: ");
        String author = sc.nextLine();
        System.out.print("ISBN: ");
        String isbn = sc.nextLine();
        int total = readInt("Total Copies: ");
        lib.addBook(new Book(id, title, author, isbn, total));
        System.out.println("✅ Book added.");
    }

    private static void addUser() {
        int id = readInt("User ID: ");
        System.out.print("Name: ");
        String name = sc.nextLine();
        String email;
        while (true) {
            System.out.print("Email (@gmail.com): ");
            email = sc.nextLine();
            if (email.endsWith("@gmail.com"))
                break;
            System.out.println("❌ Invalid email.");
        }
        lib.addUser(new User(id, name, email));
        System.out.println("✅ User added.");
    }

    private static void modifyBook() {
        int id = readInt("Book ID to modify: ");
        Book b = lib.findBook(id);
        if (b != null)
            b.modify();
        else
            System.out.println("❌ Book not found.");
    }

    private static void modifyUser() {
        int id = readInt("User ID to modify: ");
        User u = lib.findUser(id);
        if (u != null)
            u.modify();
        else
            System.out.println("❌ User not found.");
    }

    private static void deleteBook() {
        int id = readInt("Book ID to delete: ");
        Book b = lib.findBook(id);
        if (b != null) {
            lib.getBooks().remove(b);
            System.out.println("✅ Book deleted.");
        } else
            System.out.println("❌ Not found.");
    }

    private static void deleteUser() {
        int id = readInt("User ID to delete: ");
        User u = lib.findUser(id);
        if (u != null) {
            lib.getUsers().remove(u);
            System.out.println("✅ User deleted.");
        } else
            System.out.println("❌ Not found.");
    }

    // --- Issue Book ---
    private static void issueBook() {
        int bid = readInt("Book ID: ");
        int uid = readInt("User ID: ");
        int days = readInt("Loan days: ");
        Loan l = lib.issueBook(bid, uid, days);
        if (l != null)
            System.out.println("✅ Loan created. LoanCode: " + l.getLoanCode());
        else
            System.out.println("❌ Cannot issue book.");
    }

    // --- Return Book ---
    private static void returnBook() {
        System.out.print("Loan Code: ");
        String code = sc.nextLine();
        Loan loan = lib.getLoans().stream()
                .filter(l -> l.getLoanCode().equals(code))
                .findFirst()
                .orElse(null);

        if (loan == null)
            System.out.println("❌ Loan code not found!");
        else if (loan.isReturned())
            System.out.println("⚠️ Already returned on " + loan.getReturnDate());
        else {
            loan.markReturned();
            lib.findBook(loan.getBookId()).returnCopy();
            System.out.println("✅ Book returned.");
        }
    }

    // --- List ---
    private static void listMenu() {
        System.out.print("Choose: ");
        System.out.println("\n1. Books  2. Users  3. Loans");
        System.out.print("Choose: ");
        String choice = sc.nextLine().trim();

        switch (choice) {
            case "1" -> { // Books1
                System.out.printf("| %-5s | %-25s | %-20s | %-15s | %-10s |\n",
                        "ID", "Title", "Author", "ISBN", "Avail/Tot");
                System.out.println("---------------------------------------------------------------------------");
                lib.getBooks().forEach(Book::display);
            }
            case "2" -> { // Users
                System.out.printf("| %-5s | %-20s | %-30s |\n", "ID", "Name", "Email");
                System.out.println("---------------------------------------------------------------");
                lib.getUsers().forEach(User::display);
            }
            case "3" -> { // Loans
                System.out.printf("| %-10s | %-5s | %-5s | %-12s | %-12s | %-12s |\n",
                        "LoanCode", "BID", "UID", "LoanDate", "DueDate", "ReturnDate");
                System.out.println("-------------------------------------------------------------------------------");
                lib.getLoans().forEach(Loan::display);
            }
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    private static void searchMenu() {
        System.out.println("-- Search --");
        System.out.println("1. Book by ID");
        System.out.println("2. Book by Title");
        System.out.println("3. User by ID");
        int choice = readInt("Choose: ");

        switch (choice) {
            case 1 -> { // Book by ID
                int bid = readInt("Enter Book ID: ");
                Book b = lib.searchBookById(bid);
                if (b != null) {
                    System.out.printf("| %-5s | %-25s | %-20s | %-15s | %-10s |\n",
                            "ID", "Title", "Author", "ISBN", "Avail/Tot");
                    System.out
                            .println("-------------------------------------------------------------------------------");
                    b.display();
                } else
                    System.out.println("❌ Book not found!");
            }
            case 2 -> { // Book by Title
                System.out.print("Title contains: ");
                String key = sc.nextLine().trim();
                List<Book> results = lib.searchBookByTitle(key);
                if (results.isEmpty()) {
                    System.out.println("❌ No books found.");
                } else {
                    System.out.printf("| %-5s | %-25s | %-20s | %-15s | %-10s |\n",
                            "ID", "Title", "Author", "ISBN", "Avail/Tot");
                    System.out
                            .println("-------------------------------------------------------------------------------");
                    results.forEach(Book::display);
                }
            }
            case 3 -> { // User by ID
                int uid = readInt("Enter User ID: ");
                User u = lib.searchUserById(uid);
                if (u != null) {
                    System.out.printf("| %-5s | %-20s | %-30s |\n", "ID", "Name", "Email");
                    System.out.println("---------------------------------------------------------------");
                    u.display();
                } else
                    System.out.println("❌ User not found!");
            }
            default -> System.out.println("❌ Invalid choice!");
        }
    }

    // --- Load Library ---
    private static void loadLibrary() {
        System.out.print("Enter filename to load: ");
        String file = sc.nextLine();
        try {
            Library loaded = Library.loadFromFile(file);
            String ans;
            do {
                System.out.print("Merge with current library? (y = merge / n = replace): ");
                ans = sc.nextLine().trim().toLowerCase();
            } while (!ans.equals("y") && !ans.equals("n"));

            if (ans.equals("y"))
                lib.mergeLibrary(loaded);
            else
                lib = loaded;

            System.out.println("✅ Library loaded from " + file);
        } catch (Exception e) {
            System.out.println("❌ Error loading library: " + e.getMessage());
        }
    }

    // --- Save & Exit ---
    private static void saveAndExit() {
        System.out.print("Enter filename to save: ");
        String file = sc.nextLine();
        try {
            File f = new File(file);
            if (f.exists()) {
                String ans;
                do {
                    System.out.print("File exists. Merge with previous data? (y/n): ");
                    ans = sc.nextLine().trim().toLowerCase();
                } while (!ans.equals("y") && !ans.equals("n"));

                if (ans.equals("y")) {
                    Library old = Library.loadFromFile(file);
                    old.mergeLibrary(lib);
                    old.saveToFile(file);
                } else
                    lib.saveToFile(file);
            } else
                lib.saveToFile(file);
            System.out.println("✅ Library saved to " + file);
        } catch (Exception e) {
            System.out.println("❌ Error saving: " + e.getMessage());
        }
        System.out.println("Exiting...");
        sc.close();
        System.exit(0);
    }

    // --- Helper ---
    private static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Enter a valid number!");
            }
        }
    }
}
