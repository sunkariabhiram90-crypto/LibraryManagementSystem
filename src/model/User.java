package model;

import java.util.Scanner;

public class User extends Item implements Manageable {
    private String email;

    public User(int id, String name, String email) {
        super(id, name);
        this.email = email;
    }

    public String getEmail() { return email; }

    @Override
    public void modify() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Modify all fields? (y/n): ");
        String all = sc.nextLine().trim().toLowerCase();
        if (all.equals("y")) {
            System.out.print("Name: ");
            this.name = sc.nextLine();
            while (true) {
                System.out.print("Email: ");
                String e = sc.nextLine();
                if (e.endsWith("@gmail.com")) { this.email = e; break; }
                else System.out.println("❌ Invalid email.");
            }
        } else {
            System.out.print("Modify Name? (y/n): ");
            if (sc.nextLine().trim().equalsIgnoreCase("y")) {
                System.out.print("Name: ");
                this.name = sc.nextLine();
            }
            System.out.print("Modify Email? (y/n): ");
            if (sc.nextLine().trim().equalsIgnoreCase("y")) {
                while (true) {
                    System.out.print("Email: ");
                    String e = sc.nextLine();
                    if (e.endsWith("@gmail.com")) { this.email = e; break; }
                    else System.out.println("❌ Invalid email.");
                }
            }
        }
        System.out.println("✅ User updated.");
    }

    @Override
    public void display() {
        System.out.printf("| %-5d | %-20s | %-30s |\n", id, name, email);
    }
}
