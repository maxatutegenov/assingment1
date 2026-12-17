package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");

        // No-argument constructor demonstration.
        Book defaultBook = new Book();
        Member defaultMember = new Member();
        Loan defaultLoan = new Loan();

        System.out.println("\nObjects created with no-argument constructors:");
        System.out.println(defaultBook.getBookInfo());
        System.out.println(defaultMember.getMemberInfo());
        System.out.println(defaultLoan.getLoanInfo());

        // Scanner input is used to create a member through setters.
        System.out.println("\nEnter details for a library member:");
        System.out.print("Member name: ");
        String name = scanner.nextLine();

        int memberId = readInt(scanner, "Member ID (non-negative number): ");
        Member memberFromInput = new Member();
        memberFromInput.setName(name);
        memberFromInput.setMemberId(memberId);
        memberFromInput.setActive(true);
        memberFromInput.setBorrowedBooks(0);

        System.out.println("\nMember created from your input:");
        System.out.println(memberFromInput.getMemberInfo());

        // Parameterized constructors: one object of each class.
        Book book1 = new Book("The Hobbit", "J. R. R. Tolkien", 15.99, true);
        Member member2 = new Member("Amina", 102, true, 1);
        Loan loan1 = new Loan(501, 18, 0.50, false);

        System.out.println("\nObjects created with parameterized constructors:");
        System.out.println(book1.getBookInfo());
        System.out.println(member2.getMemberInfo());
        System.out.println(loan1.getLoanInfo());

        // Getters and setters: display state before and after modification.
        System.out.println("\nBook before modification:");
        System.out.println(book1.getBookInfo());
        book1.setPrice(17.50);
        book1.setTitle("The Hobbit: Illustrated Edition");
        System.out.println("Book after modification:");
        System.out.println(book1.getBookInfo());

        // Demonstrate Book methods that change state.
        System.out.println("\n--- Book operations ---");
        book1.borrowBook();
        System.out.println(book1.getBookInfo());
        book1.returnBook();
        System.out.println(book1.getBookInfo());

        // Demonstrate Member methods that return a value and change state.
        System.out.println("\n--- Member operations ---");
        System.out.println("Can " + member2.getName() + " borrow a book? " + member2.canBorrow());
        member2.borrowBook();
        member2.returnBook();
        System.out.println(member2.getMemberInfo());

        // Demonstrate Loan methods that return a value and change state.
        System.out.println("\n--- Loan operations ---");
        System.out.println(loan1.getLoanInfo());
        System.out.println("Current fine: $" + String.format("%.2f", loan1.calculateFine()));
        loan1.extendLoan(2);
        System.out.println("Fine after extension: $" + String.format("%.2f", loan1.calculateFine()));
        loan1.markReturned();
        System.out.println("Fine after return: $" + String.format("%.2f", loan1.calculateFine()));

        // Array with three Book objects and a loop.
        System.out.println("\n--- Book collection (array and loop) ---");
        Book[] books = {
            book1,
            new Book("1984", "George Orwell", 12.50, true),
            new Book("Pride and Prejudice", "Jane Austen", 10.25, false)
        };

        for (int i = 0; i < books.length; i++) {
            System.out.println((i + 1) + ". " + books[i].getBookInfo());
        }

        // Static method is called with the class name, not an object.
        System.out.println("\nTotal Book objects created: " + Book.getTotalBooksCreated());

        scanner.close();
        System.out.println("\nProgram finished.");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine(); // Consume the remaining newline.
                if (value >= 0) {
                    return value;
                }
            } else {
                scanner.nextLine(); // Discard invalid input.
            }
            System.out.println("Please enter a non-negative whole number.");
        }
    }
}
