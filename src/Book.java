package src;

import java.io.Serializable;
import java.time.LocalDate;

public class Book implements Serializable {

    private int id;
    private String title;
    private String author;
    private String category;
    private boolean available;
    private String borrowedBy;
    private LocalDate borrowedDate;
    private LocalDate dueDate;

    public Book(int id, String title, String author, String category) {
        this.id        = id;
        this.title     = title;
        this.author    = author;
        this.category  = category;
        this.available = true;
    }

    public int getId()                 { return id; }
    public String getTitle()           { return title; }
    public String getAuthor()          { return author; }
    public String getCategory()        { return category; }
    public boolean isAvailable()       { return available; }
    public String getBorrowedBy()      { return borrowedBy; }
    public LocalDate getBorrowedDate() { return borrowedDate; }
    public LocalDate getDueDate()      { return dueDate; }

    public void setAvailable(boolean v)     { this.available = v; }
    public void setBorrowedBy(String s)     { this.borrowedBy = s; }
    public void setBorrowedDate(LocalDate d){ this.borrowedDate = d; }
    public void setDueDate(LocalDate d)     { this.dueDate = d; }

    @Override
    public String toString() {
        String status = available
            ? "Available"
            : "Borrowed by " + borrowedBy + " (due: " + dueDate + ")";
        return String.format("[%d] %-30s | %-20s | %-12s | %s",
            id, title, author, category, status);
    }
}
