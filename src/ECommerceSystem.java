package products;

public class ClothingProduct extends Product {

    private String size;
    private String color;
    private String material;

    // Constructor
    public ClothingProduct(
            String id,
            String name,
            double price,
            String description,
            int stockQuantity,
            String size,
            String color,
            String material
    ) {
        super(id, name, price, description, stockQuantity);
        this.size = size;
        this.color = color;
        this.material = material;
    }

    // Clothing discount: 15%
    @Override
    public double calculateDiscount() {
        return price * 0.15;
    }

    // Display clothing-specific info
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Clothing");
        System.out.println("Size: " + size);
        System.out.println("Color: " + color);
        System.out.println("Material: " + material);
        System.out.println("-".repeat(40));
    }

    // Getters
    public String getSize() {
        return size;
    }

    public String getColor() {
        return color;
    }

    public String getMaterial() {
        return material;
    }
}
