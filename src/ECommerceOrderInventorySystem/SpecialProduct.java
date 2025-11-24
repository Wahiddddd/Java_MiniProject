package ECommerceOrderInventorySystem;

public class SpecialProduct extends Product {
    private double extraDiscountPercent;  // misal 10 = 10%

    public SpecialProduct(int id, String name, double basePrice, int stock, CategoryProduk category, double extraDiscountPercent) {
        super(id, name, basePrice, stock, category);
        this.extraDiscountPercent = extraDiscountPercent;
    }

    @Override
    public double getFinalPrice() {
        double discount = getBasePrice() * (extraDiscountPercent / 100.0);
        return getBasePrice() - discount;
    }

    public double getExtraDiscountPercent() {
        return extraDiscountPercent;
    }
}