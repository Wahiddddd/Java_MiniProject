package ECommerceOrderInventorySystem;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class OrderService {
    private InventoryService inventoryService;
    //supaya auto increment menggunakan AtomicInteger
    private AtomicInteger nextOrderId = new AtomicInteger(1);

    //constructor
    public OrderService(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    public Order checkout(Customer customer, PaymentMethod paymentMethod) throws OutOfStockException {
        List<OrderItem> cartItems = customer.getCart();
        //jika cart kosong
        if (cartItems.isEmpty()) {
            throw new IllegalStateException("Keranjang kosong");
        }

        // cek stok semua item, lalu kurangi stok
        for (OrderItem item : cartItems) {
            inventoryService.reduceStock(item.getProduct(), item.getQuantity());
        }

        // buat order baru
        int orderId = nextOrderId.getAndIncrement();
        Order order = new Order(orderId, customer, List.copyOf(cartItems));

        // proses payment
        double amount = order.calculateFinalTotal();
        paymentMethod.pay(amount);

        // ubah status
        order.setStatus(OrderStatus.PAID);

        // simpan order ke riwayat customer
        customer.addOrderToHistory(order);

        // clear cart
        customer.clearCart();

        return order;
    }
}