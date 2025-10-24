package model;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Library implements Serializable {
    private ArrayList<Book> books;
    private ArrayList<User> users;
    private ArrayList<Loan> loans;

    public Library() {
        books = new ArrayList<>();
        users = new ArrayList<>();
        loans = new ArrayList<>();
    }

    public void addBook(Book b) { books.add(b); }
    public void addUser(User u) { users.add(u); }
    public ArrayList<Book> getBooks() { return books; }
    public ArrayList<User> getUsers() { return users; }
    public ArrayList<Loan> getLoans() { return loans; }

    public Book findBook(int id) {
        return books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }
    public User findUser(int id) {
        return users.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
    }

    public Loan issueBook(int bid, int uid, int days) {
        Book b = findBook(bid);
        User u = findUser(uid);
        if (b != null && u != null && b.getAvailableCopies() > 0) {
            b.borrowCopy();
            Loan loan = new Loan(bid, uid, days);
            loans.add(loan);
            return loan;
        }
        return null;
    }

    public void mergeLibrary(Library other) {
        for (Book b : other.books)
            if (findBook(b.getId()) == null) books.add(b);
        for (User u : other.users)
            if (findUser(u.getId()) == null) users.add(u);
        loans.addAll(other.loans);
    }

    public void saveToFile(String file) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file));
        oos.writeObject(this);
        oos.close();
    }

    public static Library loadFromFile(String file) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
        Library lib = (Library) ois.readObject();
        ois.close();
        return lib;
    }

    public Book searchBookById(int id) { return findBook(id); }

    public List<Book> searchBookByTitle(String title) {
        List<Book> result = new ArrayList<>();
        for (Book b : books)
            if (b.getTitle().toLowerCase().contains(title.toLowerCase()))
                result.add(b);
        return result;
    }

    public User searchUserById(int id) { return findUser(id); }
}
