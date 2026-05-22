package src;

import java.io.*;
import java.time.LocalDate;
import java.util.*;

// Library class uses HashMap (O(1) lookup) and Stack (undo feature)
// This demonstrates core Data Structures knowledge
public class Library {

    // HashMap — O(1) book lookup by ID
    private HashMap<Integer, Book> books = new HashMap<>();

    // HashMap — O(1) student lookup by ID
    private HashMap<String, Student> students = new HashMap<>();

    // Stack — for undo last borrow operation (DSA concept)
    private Stack<String> actionHistory = new Stack<>();

    private int nextBookId = 1;
    private static final String DATA_FILE = "library_data.ser";
    private static final int MAX_BORROW   = 3;
    private static final int BORROW_DAYS  = 14;

    public Library() {
        loadData();
        if (books.isEmpty()) seedDefaultBooks();
    }

    // ── Book Operations ────────────────────────────────────────────────────────

    public void addBook(String title, String author, String category) {
        Book book = new Book(nextBookId++, title, author, category);
        books.put(book.getId(), book);
        saveData();
        System.out.println("  Book added: " + book.getTitle());
    }

    public void removeBook(int id) {
        Book book = books.get(id);
        if (book == null)          { System.out.println("  Book not found."); return; }
        if (!book.isAvailable())   { System.out.println("  Cannot remove — book is borrowed."); return; }
        books.remove(id);
        saveData();
        System.out.println("  Removed: " + book.getTitle());
    }

    public void listAllBooks() {
        if (books.isEmpty()) { System.out.println("  No books in library."); return; }
        System.out.println("\n  ID  Title                          Author               Category     Status");
        System.out.println("  " + "-".repeat(90));
        books.values().stream()
             .sorted(Comparator.comparingInt(Book::getId))
             .forEach(b -> System.out.println("  " + b));
    }

    public void searchBook(String keyword) {
        String kw = keyword.toLowerCase();
        System.out.println("\n  Search results for: \"" + keyword + "\"");
        System.out.println("  " + "-".repeat(70));
        boolean found = false;
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(kw)
             || b.getAuthor().toLowerCase().contains(kw)
             || b.getCategory().toLowerCase().contains(kw)) {
                System.out.println("  " + b);
                found = true;
            }
        }
        if (!found) System.out.println("  No books found.");
    }

    public void listAvailable() {
        System.out.println("\n  Available books:");
        System.out.println("  " + "-".repeat(70));
        books.values().stream()
             .filter(Book::isAvailable)
             .sorted(Comparator.comparingInt(Book::getId))
             .forEach(b -> System.out.println("  " + b));
    }

    // ── Student Operations ─────────────────────────────────────────────────────

    public void registerStudent(String name, String studentId) {
        if (students.containsKey(studentId)) {
            System.out.println("  Student ID already registered."); return;
        }
        students.put(studentId, new Student(name, studentId));
        saveData();
        System.out.println("  Registered: " + name + " (" + studentId + ")");
    }

    public void listStudents() {
        if (students.isEmpty()) { System.out.println("  No students registered."); return; }
        System.out.println("\n  Registered Students:");
        System.out.println("  " + "-".repeat(55));
        students.values().forEach(s -> System.out.println("  " + s));
    }

    // ── Borrow & Return ────────────────────────────────────────────────────────

    public void borrowBook(String studentId, int bookId) {
        Student student = students.get(studentId);
        Book    book    = books.get(bookId);

        if (student == null) { System.out.println("  Student not found. Please register first."); return; }
        if (book == null)    { System.out.println("  Book not found."); return; }
        if (!book.isAvailable()) {
            System.out.println("  Sorry, book is already borrowed by " + book.getBorrowedBy()); return;
        }
        if (student.getBorrowedBookIds().size() >= MAX_BORROW) {
            System.out.println("  Limit reached! Max " + MAX_BORROW + " books per student."); return;
        }

        book.setAvailable(false);
        book.setBorrowedBy(student.getName());
        book.setBorrowedDate(LocalDate.now());
        book.setDueDate(LocalDate.now().plusDays(BORROW_DAYS));
        student.borrowBook(bookId);

        // Push to history stack for undo
        actionHistory.push("BORROW:" + studentId + ":" + bookId);
        saveData();
        System.out.println("  Borrowed! Due date: " + book.getDueDate());
    }

    public void returnBook(String studentId, int bookId) {
        Student student = students.get(studentId);
        Book    book    = books.get(bookId);

        if (student == null) { System.out.println("  Student not found."); return; }
        if (book == null)    { System.out.println("  Book not found."); return; }
        if (book.isAvailable()) { System.out.println("  This book was not borrowed."); return; }

        // Check fine
        if (LocalDate.now().isAfter(book.getDueDate())) {
            long days = LocalDate.now().toEpochDay() - book.getDueDate().toEpochDay();
            System.out.println("  Overdue by " + days + " days. Fine: Rs " + (days * 2));
        }

        book.setAvailable(true);
        book.setBorrowedBy(null);
        book.setBorrowedDate(null);
        book.setDueDate(null);
        student.returnBook(bookId);

        actionHistory.push("RETURN:" + studentId + ":" + bookId);
        saveData();
        System.out.println("  Book returned successfully.");
    }

    // ── Undo last action (Stack demonstration) ─────────────────────────────────

    public void undoLastAction() {
        if (actionHistory.isEmpty()) { System.out.println("  Nothing to undo."); return; }
        String last = actionHistory.pop();
        String[] parts = last.split(":");
        String action = parts[0], sid = parts[1];
        int bid = Integer.parseInt(parts[2]);

        if (action.equals("BORROW")) {
            // Undo borrow = force return
            Book b = books.get(bid);
            Student s = students.get(sid);
            if (b != null && s != null) {
                b.setAvailable(true); b.setBorrowedBy(null);
                b.setBorrowedDate(null); b.setDueDate(null);
                s.returnBook(bid);
                saveData();
                System.out.println("  Undo borrow — book returned to shelf.");
            }
        } else {
            System.out.println("  Undo return is not supported.");
        }
    }

    // ── Stats ──────────────────────────────────────────────────────────────────

    public void showStats() {
        long total     = books.size();
        long available = books.values().stream().filter(Book::isAvailable).count();
        long borrowed  = total - available;

        System.out.println("\n  === Library Statistics ===");
        System.out.println("  Total books     : " + total);
        System.out.println("  Available       : " + available);
        System.out.println("  Borrowed        : " + borrowed);
        System.out.println("  Total students  : " + students.size());

        System.out.println("\n  Books by category:");
        Map<String, Long> byCat = new HashMap<>();
        for (Book b : books.values()) {
            byCat.put(b.getCategory(), byCat.getOrDefault(b.getCategory(), 0L) + 1);
        }
        byCat.forEach((cat, count) -> System.out.println("    " + cat + " : " + count));
    }

    // ── Data Persistence (File I/O) ────────────────────────────────────────────

    @SuppressWarnings("unchecked")
    private void loadData() {
        File f = new File(DATA_FILE);
        if (!f.exists()) return;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            books      = (HashMap<Integer, Book>)    in.readObject();
            students   = (HashMap<String, Student>)  in.readObject();
            nextBookId = (int)                        in.readObject();
        } catch (Exception e) {
            System.out.println("  Could not load saved data. Starting fresh.");
        }
    }

    private void saveData() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            out.writeObject(books);
            out.writeObject(students);
            out.writeObject(nextBookId);
        } catch (IOException e) {
            System.out.println("  Warning: Could not save data.");
        }
    }

    // ── Default books (so app isn't empty on first run) ────────────────────────

    private void seedDefaultBooks() {
        addBook("Data Structures and Algorithms",  "Thomas Cormen",   "CS");
        addBook("Clean Code",                      "Robert Martin",   "CS");
        addBook("The Pragmatic Programmer",        "Andrew Hunt",     "CS");
        addBook("Introduction to Java",            "Herbert Schildt", "CS");
        addBook("Python Crash Course",             "Eric Matthes",    "CS");
        addBook("Atomic Habits",                   "James Clear",     "Self-Help");
        addBook("Deep Work",                       "Cal Newport",     "Self-Help");
        addBook("Wings of Fire",                   "A.P.J Abdul Kalam","Biography");
    }
}
