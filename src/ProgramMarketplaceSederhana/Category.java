package ProgramMarketplaceSederhana;

import java.util.List;
import java.util.ArrayList;

class Category {
    String name;
    List<Product> products;

    Category (String name){
        this.name = name;
        products = new ArrayList<>();
    }

    public String getName(){
        return name;
    }

    public void addProduct(Product product){
        products.add(product);
    }

    public void printAllProduct(){
        System.out.println("Menampilkan semua produk");
        for (Product p : products) System.out.println(p);
    }

    //menghitung total inventory
    public double getTotalInventoryValue() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice() * p.getStock();
        }
        return total;
    }

    // Cari produk berdasarkan nama (contains)
    public Product findProductByName(String keyword) {
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                return p;
            }
        }
        return null; // Tidak ditemukan
    }
}
