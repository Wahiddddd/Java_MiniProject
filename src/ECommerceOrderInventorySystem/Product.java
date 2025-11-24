package ECommerceOrderInventorySystem;

public abstract class Product implements Pricable {
    private int id;
    private String name;
    private double basePrice;
    private int stock;
    private CategoryProduk category;

    public Product(int id, String name, double basePrice, int stock, CategoryProduk category) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
        this.stock = stock;
        this.category = category;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }
    public int getStock() { return stock; }
    public CategoryProduk getCategory() { return category; }

    public void addStock(int qty) {
        if (qty > 0) {
            this.stock += qty;
        }
    }

    public void reduceStock(int qty) throws OutOfStockException {
        if (qty > stock) {
            throw new OutOfStockException("Stok tidak cukup untuk produk: " + name +
                    " (tersedia: " + stock + ", diminta: " + qty + ")");
        }
        stock -= qty;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", basePrice=" + basePrice +
                ", stock=" + stock +
                ", category=" + category +
                '}';
    }
}
