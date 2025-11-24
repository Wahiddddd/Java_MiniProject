package ECommerceOrderInventorySystem;

public class InventoryService {

    public void reduceStock(Product product, int qty) throws OutOfStockException {
        product.reduceStock(qty);
    }

    public void restock(Product product, int qty) {
        product.addStock(qty);
    }
}
