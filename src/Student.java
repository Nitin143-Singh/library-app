package src;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Student implements Serializable {

    private String name;
    private String studentId;
    private List<Integer> borrowedBookIds;

    public Student(String name, String studentId) {
        this.name           = name;
        this.studentId      = studentId;
        this.borrowedBookIds = new ArrayList<>();
    }

    public String getName()               { return name; }
    public String getStudentId()          { return studentId; }
    public List<Integer> getBorrowedBookIds() { return borrowedBookIds; }

    public void borrowBook(int bookId)    { borrowedBookIds.add(bookId); }
    public void returnBook(int bookId)    { borrowedBookIds.remove(Integer.valueOf(bookId)); }

    @Override
    public String toString() {
        return String.format("%-15s | ID: %-10s | Books borrowed: %d",
            name, studentId, borrowedBookIds.size());
    }
}
