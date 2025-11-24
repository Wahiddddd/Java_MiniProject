package MiniCofeeShop;

public class OrderItem {
    private Menu kopi;
    private int quantity;

    OrderItem(Menu kopi, int quantity){
        this.kopi = kopi;
        this.quantity = quantity;
    }

    public int getQuantity(){
        return quantity;
    }

    public double getSubTotal(){
        return kopi.getPrice() * quantity;
    }

    @Override
    public String toString(){
        return kopi.getName() + " order: " + quantity + " sub total: Rp. " + getSubTotal();
    }
}
