package orders;

import cart.ShoppingCart;

public class OrderManager {

    // Place an order
    public static Order placeOrder(ShoppingCart cart) {

        if (cart.getItems().isEmpty()) {
            System.out.println("❌ Cannot place order. Cart is empty!");
            return null;
        }

        Order order = new Order(cart);

        System.out.println("\n🎉 ORDER CONFIRMED!");
        System.out.println("Order ID: " + order.getOrderId());

        return order;
    }
}

