package SistemKasirTokoPOSSystem;

import java.util.Scanner;

public class KasirApp {
    static void main(String[] args) {
        //entry or add product
        CashierSystem kasir = new CashierSystem();
        kasir.tambahProduk(1, "Shampoo", 21000.0);
        kasir.tambahProduk(2, "Susu", 8000);
        kasir.tambahProduk(3, "Teh Botol", 6000);
        kasir.tambahProduk(4, "Kopi", 15000);
        kasir.tambahProduk(5, "Beras 5kg", 65000);
        kasir.tambahProduk(6, "Roti", 5000);

        Scanner scan = new Scanner(System.in);
        System.out.println("\n ===== Pilih Menu =====");
        kasir.tampilkanProduk();
        System.out.println("\n1. Tambah Keranjang");
        System.out.println("2. Cetak Struk");
        System.out.println("3. Keluar");
        System.out.println("Pilih menu: ");
        int pilih = scan.nextInt();

        switch (pilih) {
            case 1 -> kasir.tambahKeKeranjang();
            case 2 -> kasir.cetakVoid();
            case 3 -> {
                System.out.println("Terima kasih! Program selesai.");
                return;
            }
            default -> System.out.println("Pilihan tidak valid!");
        }
    }
}
