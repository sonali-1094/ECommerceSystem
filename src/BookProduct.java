package products;

public class BookProduct extends Product {

    private String author;
    private String isbn;
    private int pages;

    // Constructor
    public BookProduct(
            String id,
            String name,
            double price,
            String description,
            int stockQuantity,
            String author,
            String isbn,
            int pages
    ) {
        super(id, name, price, description, stockQuantity);
        this.author = author;
        this.isbn = isbn;
        this.pages = pages;
    }

    // Books discount: 10%
    @Override
    public double calculateDiscount() {
        return price * 0.10;
    }

    // Display book-specific info
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Book");
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Pages: " + pages);
        System.out.println("-".repeat(40));
    }

    // Getters
    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getPages() {
        return pages;
    }
}
