import java.util.ArrayList;
import java.util.Date;
import java.util.List;


// ==================== BOOK CLASS ====================
class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean available;

    // Constructor 1 (overloaded)
    public Book(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
        this.author = "Unknown Author";
        this.available = true;
    }

    // Constructor 2 (overloaded)
    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    // Getters and Setters
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return "Book{" +
                "ISBN='" + isbn + '\'' +
                ", Title='" + title + '\'' +
                ", Author='" + author + '\'' +
                ", Available=" + available +
                '}';
    }
}

// ==================== MEMBER CLASS ====================
class Member {
    private String memberID;
    private String name;
    private List<Loan> loans;

    public Member(String memberID, String name) {
        this.memberID = memberID;
        this.name = name;
        this.loans = new ArrayList<>();
    }

    public String getMemberID() { return memberID; }
    public String getName() { return name; }
    public List<Loan> getLoans() { return loans; }

    public void addLoan(Loan loan) {
        loans.add(loan);
    }

    public void removeLoan(Loan loan) {
        loans.remove(loan);
    }

    @Override
    public String toString() {
        return "Member{" +
                "ID='" + memberID + '\'' +
                ", Name='" + name + '\'' +
                ", Loans=" + loans.size() +
                '}';
    }
}

// ==================== LOAN CLASS ====================
class Loan {
    private Member member;
    private Book book;
    private Date borrowDate;
    private Date dueDate;

    public Loan(Member member, Book book, Date borrowDate, Date dueDate) {
        this.member = member;
        this.book = book;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
    }

    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public Date getBorrowDate() { return borrowDate; }
    public Date getDueDate() { return dueDate; }

    @Override
    public String toString() {
        return "Loan{Member=" + member.getName() +
                ", Book='" + book.getTitle() + '\'' +
                ", Borrow=" + borrowDate +
                ", Due=" + dueDate + '}';
    }
}

// ==================== LIBRARY CLASS ====================
class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Added book: " + book.getTitle());
    }

    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Registered member: " + member.getName());
    }

    /**
     * Enforces business rule: A book can have at most one active loan
     */
    public boolean lendBook(Book book, Member member, Date dueDate) {
        if (!book.isAvailable()) {
            System.out.println(" ERROR: '" + book.getTitle() + "' is already on loan.");
            return false;
        }

        Date borrowDate = new Date();
        Loan loan = new Loan(member, book, borrowDate, dueDate);

        book.setAvailable(false);
        member.addLoan(loan);

        System.out.println(" SUCCESS: '" + book.getTitle() + "' lent to " + member.getName());
        return true;
    }

    public boolean returnBook(Book book) {
        if (book.isAvailable()) {
            System.out.println(" Book is already available.");
            return false;
        }

        book.setAvailable(true);
        System.out.println(" '" + book.getTitle() + "' returned successfully.");
        return true;
    }

    public Book searchBookByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Library{Books=" + books.size() + ", Members=" + members.size() + "}";
    }
}

// ==================== MAIN DEMO CLASS ====================
public class LibrarySystem {
    public static void main(String[] args) {
        Library library = new Library();

        // Create Books using both constructors
        Book book1 = new Book("ISBN001", "Java Programming", "James Gosling");
        Book book2 = new Book("ISBN002", "Clean Code");
        Book book3 = new Book("ISBN003", "Design Patterns", "Gang of Four");

        // Create Members
        Member member1 = new Member("M001", "Wakaperi Noah");
        Member member2 = new Member("M002", "Mwesigwa Jimmy");

        // Add to Library
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.registerMember(member1);
        library.registerMember(member2);

        System.out.println("\n=== BEFORE OPERATIONS ===");
        System.out.println(library);

        // Successful lend
        library.lendBook(book1, member1, new Date(System.currentTimeMillis() + 864000000L)); // 10 days

        // Attempt invalid lend (should be rejected)
        library.lendBook(book1, member2, new Date());

        // Return book
        library.returnBook(book1);

        // Lend another book
        library.lendBook(book2, member2, new Date());

        System.out.println("\n=== AFTER OPERATIONS ===");
        System.out.println(library);
        System.out.println("Noah's active loans: " + member1.getLoans().size());
        System.out.println("Jimmy's active loans: " + member2.getLoans().size());
    }
}