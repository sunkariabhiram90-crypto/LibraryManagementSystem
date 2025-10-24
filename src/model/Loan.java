package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

public class Loan implements Serializable {
    private String loanCode;
    private int bookId;
    private int userId;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private boolean returned;

    public Loan(int bookId, int userId, int days) {
        this.loanCode = UUID.randomUUID().toString().substring(0, 8);
        this.bookId = bookId;
        this.userId = userId;
        this.loanDate = LocalDate.now();
        this.dueDate = loanDate.plusDays(days);
        this.returned = false;
    }

    public String getLoanCode() {
        return loanCode;
    }

    public int getBookId() {
        return bookId;
    }

    public int getUserId() {
        return userId;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public void markReturned() {
        this.returned = true;
        this.returnDate = LocalDate.now();
    }

    public void display() {
        System.out.printf("| %-10s | %-5d | %-5d | %-12s | %-12s | %-12s |\n",
                loanCode, bookId, userId, getLoanDate(), getDueDate(), getReturnDate());
    }
}
