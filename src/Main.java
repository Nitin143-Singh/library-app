package src;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Library library = new Library();

    public static void main(String[] args) {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║   Student Library Management System  ║");
        System.out.println("║         Built by Nitin Singh         ║");
        System.out.println("╚══════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("  Enter choice: ");
            System.out.println();

            switch (choice) {

                // ── Books ──────────────────────────────────────────────────────
                case 1 -> library.listAllBooks();
                case 2 -> library.listAvailable();
                case 3 -> {
                    System.out.print("  Search (title / author / category): ");
                    library.searchBook(sc.nextLine().trim());
                }
                case 4 -> {
                    System.out.print("  Title   : "); String title = sc.nextLine().trim();
                    System.out.print("  Author  : "); String author = sc.nextLine().trim();
                    System.out.print("  Category: "); String cat = sc.nextLine().trim();
                    library.addBook(title, author, cat);
                }
                case 5 -> {
                    int id = readInt("  Book ID to remove: ");
                    library.removeBook(id);
                }

                // ── Students ───────────────────────────────────────────────────
                case 6 -> library.listStudents();
                case 7 -> {
                    System.out.print("  Student name: ");  String name = sc.nextLine().trim();
                    System.out.print("  Student ID  : ");  String sid  = sc.nextLine().trim();
                    library.registerStudent(name, sid);
                }

                // ── Borrow / Return ────────────────────────────────────────────
                case 8 -> {
                    System.out.print("  Student ID: "); String sid = sc.nextLine().trim();
                    int bid = readInt("  Book ID   : ");
                    library.borrowBook(sid, bid);
                }
                case 9 -> {
                    System.out.print("  Student ID: "); String sid = sc.nextLine().trim();
                    int bid = readInt("  Book ID   : ");
                    library.returnBook(sid, bid);
                }

                // ── Extra features ─────────────────────────────────────────────
                case 10 -> library.showStats();
                case 11 -> library.undoLastAction();
                case 0  -> { System.out.println("  Goodbye!"); running = false; }
                default -> System.out.println("  Invalid choice. Try again.");
            }
            System.out.println();
        }
        sc.close();
    }

    static void printMenu() {
        System.out.println("┌─────────────────────────────────┐");
        System.out.println("│           MAIN MENU             │");
        System.out.println("├─────────────────────────────────┤");
        System.out.println("│  BOOKS                          │");
        System.out.println("│  1. View all books              │");
        System.out.println("│  2. View available books        │");
        System.out.println("│  3. Search books                │");
        System.out.println("│  4. Add new book                │");
        System.out.println("│  5. Remove book                 │");
        System.out.println("├─────────────────────────────────┤");
        System.out.println("│  STUDENTS                       │");
        System.out.println("│  6. View all students           │");
        System.out.println("│  7. Register student            │");
        System.out.println("├─────────────────────────────────┤");
        System.out.println("│  BORROW / RETURN                │");
        System.out.println("│  8. Borrow a book               │");
        System.out.println("│  9. Return a book               │");
        System.out.println("├─────────────────────────────────┤");
        System.out.println("│ 10. Statistics                  │");
        System.out.println("│ 11. Undo last action            │");
        System.out.println("│  0. Exit                        │");
        System.out.println("└─────────────────────────────────┘");
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = Integer.parseInt(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("  Please enter a number.");
            }
        }
    }
}
