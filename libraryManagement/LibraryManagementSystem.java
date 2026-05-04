package libraryManagement;

import java.util.ArrayList;

class Book {
    private String title;
    private String author;
    private String isbn;
    private boolean isBorrowed;

    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.isBorrowed = false;  // Initial book is not borrowed
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    //    public void setTitle(String title) {
//        this.title = title;
//    }
//    public void setAuthor(String author) {
//        this.author = author;
//    }
//    public void setIsbn(String isbn) {
//        this.isbn = isbn;
//    }
    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }

    @Override
    public String toString() {
        return "Title:" + title + ",Author:" + author + ",ISBN:" + isbn + ",Borrowed:" + isBorrowed;
    }
}

class Member {
    private String memberId;
    private String name;
    private Book borrowedBook; // A member can borrow one bool at a time

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.borrowedBook = null; // Initially the member has not borrowed any book
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public Book getBorrowedBook() {
        return borrowedBook;
    }

    public void setBorrowedBook(Book borrowedBook) {
        this.borrowedBook = borrowedBook;

    }

    @Override
    public String toString() {
        return "Member ID:" + memberId + ",Name:" + name + ",Borrowed Book:" + (borrowedBook == null ? "None" : borrowedBook.getTitle());
    }
}

class Library {
    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void addMember(Member member) {
        members.add(member);
    }

    public Book findBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null; // Book not found
    }

    public Member findMember(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null; // Member not found
    }

    public void borrowBook(String memberId, String isbn) {
        Member member = findMember(memberId);
        Book book = findBook(isbn);

        if (member != null && book != null && !book.isBorrowed() && member.getBorrowedBook() == null) {
            book.setBorrowed(true);
            member.setBorrowedBook(book);
            System.out.println(book.getTitle() + " borrowed by " + member.getName());
        } else {
            System.out.println("Error borrowing book. Check member ID, ISBN, or book availability.");
        }
    }

    public void returnBook(String memberId) {
        Member member = findMember(memberId);
        if (member != null && member.getBorrowedBook() != null) {
            Book book = member.getBorrowedBook();
            book.setBorrowed(false);
            member.setBorrowedBook(null);
            System.out.println(book.getTitle() + " returned by " + member.getName());
        } else {
            System.out.println("Error returning book. Member has not borrowed a book or member ID is invalid.");
        }
    }

    public void displayBooks() {
        for (Book book : books) {
            System.out.println(book);
        }
    }

    public void displayMembers() {
        for (Member member : members) {
            System.out.println(member);
        }
    }
}


public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library library = new Library();

        // Add books
        library.addBook(new Book("The God of Small Things", "Arundhati Roy", "978-0143028574"));
        library.addBook(new Book("Midnight's Children", "Salman Rushdie", "978-0099511892"));
        library.addBook(new Book("Train of Pakistan", "Khushwant singh", "978-0143065883"));


        // Add members
        library.addMember(new Member("M001", "Amit"));
        library.addMember(new Member("M002", "Ajit"));

        // Borrow a book
        library.borrowBook("M001", "978-0547928227");
        library.borrowBook("M002", "978-0141439518");

        // Try to borrow the same book again
        library.borrowBook("M003", "978-0547928227");

        // Return a book
        library.returnBook("M001");

        // Display books and members
        System.out.println("\nBooks:");
        library.displayBooks();
        System.out.println("\nMembers:");
        library.displayMembers();
    }
}