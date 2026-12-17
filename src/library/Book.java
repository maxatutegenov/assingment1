package library;

public class Book {
    private String title;
    private String author;
    private double price;
    private boolean available;

    private static int totalBooksCreated = 0;

    public Book() {
        this("Unknown title", "Unknown author", 0.0, true);
    }

    public Book(String title, String author, double price, boolean available) {
        this.title = title;
        this.author = author;
        setPrice(price);
        this.available = available;
        totalBooksCreated++;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        }
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author != null && !author.trim().isEmpty()) {
            this.author = author;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price cannot be negative. The previous value is kept.");
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Returns a readable description based on this book's attributes.
    public String getBookInfo() {
        return "Title: " + title + ", Author: " + author
                + ", Price: $" + String.format("%.2f", price)
                + ", Available: " + (available ? "Yes" : "No");
    }

    // Changes the availability state when the book is borrowed.
    public void borrowBook() {
        if (available) {
            available = false;
            System.out.println("\"" + title + "\" has been borrowed.");
        } else {
            System.out.println("\"" + title + "\" is already borrowed.");
        }
    }

    // Changes the availability state when the book is returned.
    public void returnBook() {
        if (!available) {
            available = true;
            System.out.println("\"" + title + "\" has been returned.");
        } else {
            System.out.println("\"" + title + "\" was already available.");
        }
    }

    public static int getTotalBooksCreated() {
        return totalBooksCreated;
    }
}
