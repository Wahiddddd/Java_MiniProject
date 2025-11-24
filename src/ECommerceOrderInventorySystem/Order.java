package ECommerceOrderInventorySystem;

import java.util.List;

public class Order {
    private int orderId;
    private Customer customer;
    private List<OrderItem> items;
    private double taxRate = 0.10;   // misal 10%
    private OrderStatus status;

    public Order(int orderId, Customer customer, List<OrderItem> items) {
        this.orderId = orderId;
        this.customer = customer;
        this.items = items;
        this.status = OrderStatus.CREATED;
    }

    public int getOrderId() { return orderId; }
    public Customer getCustomer() { return customer; }
    public List<OrderItem> getItems() { return items; }
    public OrderStatus getStatus() { return status; }

    public double calculateTotalBeforeTax() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public double calculateTax() {
        return calculateTotalBeforeTax() * taxRate;
    }

    public double calculateFinalTotal() {
        return calculateTotalBeforeTax() + calculateTax();
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void printInvoice() {
        System.out.println("=== INVOICE ===");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Items:");
        for (OrderItem item : items) {
            System.out.println("  - " + item.getProduct().getName() +
                    " x" + item.getQuantity() +
                    " @ " + item.getProduct().getFinalPrice() +
                    " = " + item.getSubtotal());
        }
        System.out.printf("Subtotal: %.2f%n", calculateTotalBeforeTax());
        System.out.printf("Tax (%.0f%%): %.2f%n", taxRate * 100, calculateTax());
        System.out.printf("Total: %.2f%n", calculateFinalTotal());
    }
}