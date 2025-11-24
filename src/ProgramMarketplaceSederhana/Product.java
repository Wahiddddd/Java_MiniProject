package ProgramMarketplaceSederhana;

class Product {
    String name;
    double price;
    int stock;

    Product(String name, double price, int stock){
        this.name = name;
        this.price = price;
        setStock(stock);
    }

    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }

    public int getStock(){
        return stock;
    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Stok tidak boleh negatif!");
        }
    }

    // Kurangi stok saat dibeli
    public boolean reduceStock(int qty) {
        if (qty <= 0) {
            System.out.println("Jumlah harus lebih dari 0");
            return false;
        }
        if (stock < qty) {
            System.out.println("⚠️ Stok tidak cukup untuk " + name);
            return false;
        }
        this.stock -= qty;
        return true; // tanda berhasil
    }


    @Override
    public String toString(){
        return name + ", harga : " + price + ", stock barang : " + stock;
    }
}
