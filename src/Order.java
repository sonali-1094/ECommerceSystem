package com.ecommerce.orders;

import com.ecommerce.cart.ShoppingCart;
import java.util.Date;

/**
 * Order class
 * Demonstrates static members and order processing
 */
public class Order {

    private static int orderCounter = 1000;   // static variable
    private String orderId;
    private Date orderDate;
    private ShoppingCart cart;
    private double finalAmount;

    // Constructor
    public Order(ShoppingCart cart) {
        this.orderId = "ORD" + (orderCounter++);
        this.orderDate = new Date();
        this.cart = cart;
        this.finalAmount = calculateFinalAmount();
    }

    // Calculate final amount with GST
    private double calculateFinalAmount() {
        double total = cart.getTotalAmount();
        return total + (total * 0.18); // 18% GST
    }

    // Display order details
    public void displayOrder() {
        System.out.println("\n=== ORDER DETAILS ===");
        System.out.println("Order ID: " + orderId);
        System.out.println("Order Date: " + orderDate);

        cart.displayCart();

        System.out.println("\nOrder Summary:");
        System.out.println("Subtotal: ₹" + cart.getTotalAmount());
        System.out.println("GST (18%): ₹" + (cart.getTotalAmount() * 0.18));
        System.out.println("Final Amount: ₹" + finalAmount);
        System.out.println("Thank you for your order!");
    }

    // Getter
    public String getOrderId() {
        return orderId;
    }
}

