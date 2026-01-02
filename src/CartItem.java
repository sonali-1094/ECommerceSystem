package cart;

import products.Product;

public class CartItem {

    private Product product;
    private int quantity;

    // Constructor
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    // Getters & Setters
    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Total price for this cart item
    public double getItemTotal() {
        return product.getFinalPrice() * quantity;
    }
}
