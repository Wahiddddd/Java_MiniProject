package ECommerceOrderInventorySystem;

public class OutOfStockException extends Exception {

    // Constructor yang menerima pesan error
    public OutOfStockException(String message) {
        super(message);
    }

}
