package SistemKasirTokoPOSSystem;

public class TransactionItem {
    Product product;
    int quantity;

    TransactionItem(Product product, int quantity){
        this.product = product;
        this.quantity = quantity;
    }

    public double getSubTotal(){
        return product.getPrice() * quantity;
    }
}
