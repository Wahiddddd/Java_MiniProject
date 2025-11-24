package SistemPemesananRestoran;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class Order {
    List<MenuItem> cart;
    LocalDateTime date;
    Order(List<MenuItem> cart, LocalDateTime date){
        this.cart = cart;
        this.date = date;
    }

    //membuat method add item
    public void addItem(String itemName, List<MenuItem> menuList) {
        for (MenuItem menu : menuList) {
            if (menu.getName().equalsIgnoreCase(itemName)) {
                cart.add(menu);
                System.out.println("Berhasil menambahkan item ke cart: " + menu.getName());
                return;
            }
        }
        System.out.println("Item " + itemName + " tidak ada di menu.");
    }

    //membuat method hapus item
    public void removeItem(int index) {
        if (index >= 0 && index < cart.size()) {
            MenuItem removed = cart.remove(index);
            System.out.println("Item " + removed.getName() + " berhasil dihapus dari cart.");
        } else {
            System.out.println("Index tidak valid. Silakan cek nomor item pada struk.");
        }
    }

    public double calculateTotal(){
        double total = 0;
        for (MenuItem item : cart){
            total += item.getPrice();
        }
        return total;
    }

    public void printReceipt() {
        System.out.println("===== STRUK PEMBELIAN =====");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        System.out.println("Tanggal: " + date.format(formatter));
        System.out.println();

        for (int i = 0; i < cart.size(); i++) {
            MenuItem item = cart.get(i);
            System.out.println((i + 1) + ". " + item.getName() + " - Rp " + item.getPrice());
        }

        System.out.println("---------------------------");
        System.out.println("Total: Rp " + calculateTotal());
        System.out.println("===========================\n");
    }

    // Getter tambahan (opsional)
    public List<MenuItem> getCart() {
        return cart;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void addItem(MenuItem item) {
        cart.add(item);
        System.out.println("Item " + item.getName() + " berhasil ditambahkan ke pesanan.");
    }

}
