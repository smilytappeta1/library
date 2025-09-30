import java.util.*;

class Book {
    private int id;
    private String title;
    private String author;
    private boolean isIssued;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return isIssued; }
    public void setIssued(boolean issued) { isIssued = issued; }

    @Override
    public String toString() {
        return id + ". " + title + " by " + author + (isIssued ? " (Issued)" : " (Available)");
    }
}

class Member {
    private int memberId;
    private String name;

    public Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public int getMemberId() { return memberId; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return memberId + ". " + name;
    }
}

class Library {
    private Map<Integer, Book> books = new HashMap<>();
    private Map<Integer, Member> members = new HashMap<>();
    private Map<Integer, Integer> issuedBooks = new HashMap<>(); // bookId -> memberId

    // Book Operations
    public void addBook(int id, String title, String author) {
        if (books.containsKey(id)) {
            System.out.println("Book ID already exists!");
            return;
        }
        books.put(id, new Book(id, title, author));
        System.out.println("Book added successfully.");
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        books.values().forEach(System.out::println);
    }

    public void searchBook(String keyword) {
        boolean found = false;
        for (Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                book.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) System.out.println("No matching books found.");
    }

    public void removeBook(int id) {
        if (books.containsKey(id)) {
            if (books.get(id).isIssued()) {
                System.out.println("Cannot remove, book is currently issued.");
            } else {
                books.remove(id);
                System.out.println("Book removed.");
            }
        } else {
            System.out.println("Book not found.");
        }
    }

    // Member Operations
    public void addMember(int memberId, String name) {
        if (members.containsKey(memberId)) {
            System.out.println("Member ID already exists!");
            return;
        }
        members.put(memberId, new Member(memberId, name));
        System.out.println("Member added successfully.");
    }

    public void viewMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }
        members.values().forEach(System.out::println);
    }

    // Issue/Return
    public void issueBook(int bookId, int memberId) {
        if (!books.containsKey(bookId)) {
            System.out.println("Book not found.");
            return;
        }
        if (!members.containsKey(memberId)) {
            System.out.println("Member not found.");
            return;
        }
        Book book = books.get(bookId);
        if (book.isIssued()) {
            System.out.println("Book already issued.");
        } else {
            book.setIssued(true);
            issuedBooks.put(bookId, memberId);
            System.out.println("Book issued to " + members.get(memberId).getName());
        }
    }

    public void returnBook(int bookId) {
        if (!issuedBooks.containsKey(bookId)) {
            System.out.println("This book was not issued.");
            return;
        }
        Book book = books.get(bookId);
        book.setIssued(false);
        issuedBooks.remove(bookId);
        System.out.println("Book returned successfully.");
    }

    public void viewIssuedBooks() {
        if (issuedBooks.isEmpty()) {
            System.out.println("No books are currently issued.");
            return;
        }
        for (Map.Entry<Integer, Integer> entry : issuedBooks.entrySet()) {
            Book book = books.get(entry.getKey());
            Member member = members.get(entry.getValue());
            System.out.println(book.getTitle() + " -> Issued to: " + member.getName());
        }
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Add Member");
            System.out.println("6. View Members");
            System.out.println("7. Issue Book");
            System.out.println("8. Return Book");
            System.out.println("9. View Issued Books");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    library.addBook(id, title, author);
                    break;
                case 2:
                    library.viewBooks();
                    break;
                case 3:
                    System.out.print("Enter keyword: ");
                    String keyword = sc.nextLine();
                    library.searchBook(keyword);
                    break;
                case 4:
                    System.out.print("Enter Book ID: ");
                    int removeId = sc.nextInt();
                    library.removeBook(removeId);
                    break;
                case 5:
                    System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt(); sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    library.addMember(memberId, name);
                    break;
                case 6:
                    library.viewMembers();
                    break;
                case 7:
                    System.out.print("Enter Book ID: ");
                    int bId = sc.nextInt();
                    System.out.print("Enter Member ID: ");
                    int mId = sc.nextInt();
                    library.issueBook(bId, mId);
                    break;
                case 8:
                    System.out.print("Enter Book ID: ");
                    int rbId = sc.nextInt();
                    library.returnBook(rbId);
                    break;
                case 9:
                    library.viewIssuedBooks();
                    break;
                case 0:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
