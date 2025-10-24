package model;

import java.util.Scanner;

public class Book extends Item implements Manageable {
    private String author;
    private String isbn;
    private int totalCopies;
    private int availableCopies;

    public Book(int id, String title, String author, String isbn, int totalCopies) {
        super(id, title);
        this.author = author;
        this.isbn = isbn;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public String getTitle() { return name; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    public void borrowCopy() { if (availableCopies > 0) availableCopies--; }
    public void returnCopy() { if (availableCopies < totalCopies) availableCopies++; }

    @Override
    public void modify() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Modify all fields? (y/n): ");
        String all = sc.nextLine().trim().toLowerCase();
        if (all.equals("y")) {
            System.out.print("Title: ");
            this.name = sc.nextLine();
            System.out.print("Author: ");
            this.author = sc.nextLine();
            System.out.print("ISBN: ");
            this.isbn = sc.nextLine();
            System.out.print("Total Copies: ");
            this.totalCopies = Integer.parseInt(sc.nextLine());
            this.availableCopies = totalCopies;
        } else {
            System.out.print("Modify Title? (y/n): ");
            if (sc.nextLine().trim().equalsIgnoreCase("y")) {
                System.out.print("Title: ");
                this.name = sc.nextLine();
            }
            System.out.print("Modify Author? (y/n): ");
            if (sc.nextLine().trim().equalsIgnoreCase("y")) {
                System.out.print("Author: ");
                this.author = sc.nextLine();
            }
            System.out.print("Modify ISBN? (y/n): ");
            if (sc.nextLine().trim().equalsIgnoreCase("y")) {
                System.out.print("ISBN: ");
                this.isbn = sc.nextLine();
            }
            System.out.print("Modify Total Copies? (y/n): ");
            if (sc.nextLine().trim().equalsIgnoreCase("y")) {
                System.out.print("Total Copies: ");
                this.totalCopies = Integer.parseInt(sc.nextLine());
                this.availableCopies = totalCopies;
            }
        }
        System.out.println("✅ Book updated.");
    }

    @Override
public void display() {
    // Print in table row format
    System.out.printf("| %-5d | %-25s | %-20s | %-15s | %-7d/%-7d |\n",
            id, name , author, isbn, availableCopies, totalCopies);
}
}
