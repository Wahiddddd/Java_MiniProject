package ECommerceOrderInventorySystem;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private int id;
    private String name;
    private String email;
    private List<Order> orderHistory;
    private List<OrderItem> cart;

    public Customer(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.orderHistory = new ArrayList<>();
        this.cart = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<Order> getOrderHistory() { return orderHistory; }
    public List<OrderItem> getCart() { return cart; }

    public void addToCart(Product product, int qty) {
        // cek apakah sudah ada di cart
        for (OrderItem item : cart) {
            if (item.getProduct().getId() == product.getId()) {
                item.setQuantity(item.getQuantity() + qty);
                return;
            }
        }
        cart.add(new OrderItem(product, qty));
    }

    public void clearCart() {
        cart.clear();
    }

    public void addOrderToHistory(Order order) {
        orderHistory.add(order);
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}

