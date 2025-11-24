package ProgramMarketplaceSederhana;

import java.util.List;
import java.util.ArrayList;

class Store {
    List<Category> categories;

    Store(){
        categories = new ArrayList<>();
    }

    //method menambahkan category
    public void addCategory(Category category){
        categories.add(category);
    }

    //menampilkan barang produk berdasarkan category
    public void showProductByCategory(String categoryName){
        boolean found = false;
        for (Category c : categories){
            if(c.getName().equalsIgnoreCase(categoryName)){
                c.printAllProduct();
                found = true;
                break;
            }
        }
        if (!found){
            System.out.println("Kategori tidak ditemukan");
        }
    }

    //menampilkan update stok terbaru
    public void buyProduct(String productName, int qty){
        boolean found = false;

        for (Category c : categories){
            Product p = c.findProductByName(productName);
            if (p != null){
                if (p.stock >= qty){
                    p.stock -= qty;
                    System.out.println("Pembelian berhasil. Stok terbaru: " + p.stock);
                } else {
                    System.out.println("Stok tidak mencukupi!");
                }
                found = true;
                break;
            }
        }
        if (!found){
            System.out.println("Produk tidak ditemukan.");
        }
    }

    //mencari produk disemua kategori
    public void searchProduct(String name){
        boolean found = false;

        for(Category c : categories){
            Product p = c.findProductByName(name);
            if(p != null){
                System.out.println("Produk ditemukan pada kategori: " + c.getName());
                System.out.println(p);
                found = true;
            }
        }

        if(!found){
            System.out.println("Produk tidak ditemukan.");
        }
    }

}
