package SistemPemesananRestoran;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MainRestoran {
    static void main(String[] args) {
        // ====== 1️⃣ Membuat daftar menu restoran ======
        ArrayList<MenuItem> daftarMenu = new ArrayList<>();

        daftarMenu.add(new Food("Nasi Goreng", 15000, "Pedas"));
        daftarMenu.add(new Food("Mie Ayam", 12000, "Sedang"));
        daftarMenu.add(new Drink("Es Teh", 5000, "Large"));
        daftarMenu.add(new Drink("Kopi Hitam", 8000, "Small"));

        // ====== 2️⃣ Membuat order baru (keranjang pesanan) ======
        Order order = new Order(new ArrayList<>(), LocalDateTime.now());

        // ====== 3️⃣ Membuat Cafe dengan daftar menu dan order ======
        Cafe cafe = new Cafe(daftarMenu, order);

        // ====== 4️⃣ Menampilkan daftar menu ======
        System.out.println("\n=== SELAMAT DATANG DI CAFE JAVA ===");
        cafe.showMenu();

        // ====== 5️⃣ Pelanggan memilih menu berdasarkan index ======
        System.out.println("\n--- Pelanggan memilih menu ---");
        cafe.selectMenu(0); // pilih Nasi Goreng
        cafe.selectMenu(2); // pilih Es Teh
        cafe.selectMenu(1); // pilih Mie Ayam

        // ====== 6️⃣ Menampilkan struk pemesanan ======
        System.out.println("\n=== STRUK PESANAN ===");
        order.printReceipt();
    }
}
