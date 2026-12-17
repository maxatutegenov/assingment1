package library;

public class Member {
    private String name;
    private int memberId;
    private boolean active;
    private int borrowedBooks;

    public Member() {
        this("Unknown member", 0, true, 0);
    }

    public Member(String name, int memberId, boolean active, int borrowedBooks) {
        this.name = name;
        setMemberId(memberId);
        this.active = active;
        setBorrowedBooks(borrowedBooks);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        if (memberId >= 0) {
            this.memberId = memberId;
        } else {
            System.out.println("Member ID cannot be negative.");
        }
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(int borrowedBooks) {
        if (borrowedBooks >= 0) {
            this.borrowedBooks = borrowedBooks;
        } else {
            System.out.println("Borrowed-book count cannot be negative.");
        }
    }

    // Returns whether this member is allowed to borrow another book.
    public boolean canBorrow() {
        return active && borrowedBooks < 3;
    }

    // Updates the member's state after a successful borrowing.
    public void borrowBook() {
        if (canBorrow()) {
            borrowedBooks++;
            System.out.println(name + " now has " + borrowedBooks + " borrowed book(s).");
        } else {
            System.out.println(name + " cannot borrow a book (inactive or limit reached).");
        }
    }

    // Updates the member's state after returning a book.
    public void returnBook() {
        if (borrowedBooks > 0) {
            borrowedBooks--;
            System.out.println(name + " now has " + borrowedBooks + " borrowed book(s).");
        } else {
            System.out.println(name + " has no books to return.");
        }
    }

    public String getMemberInfo() {
        return "Name: " + name + ", ID: " + memberId
                + ", Active: " + active + ", Borrowed books: " + borrowedBooks;
    }
}
