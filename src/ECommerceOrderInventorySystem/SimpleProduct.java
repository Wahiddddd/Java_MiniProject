package ECommerceOrderInventorySystem;

public class SimpleProduct extends Product {

    public SimpleProduct(int id, String name, double basePrice, int stock, CategoryProduk category) {
        super(id, name, basePrice, stock, category);
    }

    @Override
    public double getFinalPrice() {
        return getBasePrice();
    }
}
