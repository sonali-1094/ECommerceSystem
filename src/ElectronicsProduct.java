package com.ecommerce.products;

/**
 * ElectronicsProduct class
 * Demonstrates Inheritance and Method Overriding
 */
public class ElectronicsProduct extends Product {

    private String brand;
    private int warrantyMonths;

    // Constructor
    public ElectronicsProduct(String id, String name, double price,
                              String description, int stockQuantity,
                              String brand, int warrantyMonths) {
        super(id, name, price, description, stockQuantity);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    // Overriding abstract method
    @Override
    public double calculateDiscount() {
        // Electronics get 10% discount
        return price * 0.10;
    }

    // Overriding display method
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Electronics");
        System.out.println("Brand: " + brand);
        System.out.println("Warranty: " + warrantyMonths + " months");
        System.out.println("-".repeat(40));
    }

    // Getters
    public String getBrand() {
        return brand;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }
}

