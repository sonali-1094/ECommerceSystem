package cart;

import products.Product;
import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private List<CartItem> items;
    private double totalAmount;

    public ShoppingCart() {
        items = new ArrayList<>();
        totalAmount = 0;
    }

    // Add product to cart
    public void addItem(Product product, int quantity) {

        // If product already exists, increase quantity
        for (CartItem item : items) {
            if (item.getProduct().getId().equals(product.getId())) {
                item.setQuantity(item.getQuantity() + quantity);
                calculateTotal();
                return;
            }
        }

        // Otherwise add new item
        items.add(new CartItem(product, quantity));
        calculateTotal();
    }

    // Remove product from cart
    public void removeItem(String productId) {
        items.removeIf(item ->
                item.getProduct().getId().equals(productId));
        calculateTotal();
    }

    // Update quantity
    public void updateQuantity(String productId, int quantity) {
        for (CartItem item : items) {
            if (item.getProduct().getId().equals(productId)) {
                item.setQuantity(quantity);
                calculateTotal();
                return;
            }
        }
    }

    // Calculate cart total
    private void calculateTotal() {
        totalAmount = 0;
        for (CartItem item : items) {
            totalAmount += item.getItemTotal();
        }
    }

    // Display cart
    public void displayCart() {
        System.out.println("\n=== SHOPPING CART ===");

        if (items.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        System.out.printf("%-12s %-20s %-10s %-8s %-12s\n",
                "Product ID", "Name", "Price", "Qty", "Total");
        System.out.println("-".repeat(70));

        for (CartItem item : items) {
            Product p = item.getProduct();
            System.out.printf("%-12s %-20s ₹%-9.2f %-8d ₹%-11.2f\n",
                    p.getId(),
                    p.getName(),
                    p.getFinalPrice(),
                    item.getQuantity(),
                    item.getItemTotal());
        }

        System.out.println("-".repeat(70));
        System.out.printf("Total Amount: ₹%.2f\n", totalAmount);
    }

    // Getters
    public double getTotalAmount() {
        return totalAmount;
    }

    public List<CartItem> getItems() {
        return items;
    }
}
