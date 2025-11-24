package MiniCofeeShop;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Class utama (Aplikasi)
public class CafeApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Daftar menu kopi
        List<Menu> daftarMenu = new ArrayList<>();
        daftarMenu.add(new Menu(1, "Espresso", 20000));
        daftarMenu.add(new Menu(2, "Cappuccino", 25000));
        daftarMenu.add(new Menu(3, "Latte", 30000));
        daftarMenu.add(new Menu(4, "Mocha", 35000));
        daftarMenu.add(new Menu(5, "Americano", 22000));

        Transaction transaksi = new Transaction();

        System.out.println("=== Selamat Datang di CoffeeShop ===");

        char lanjut = 'y'; // nilai awal supaya bisa masuk ke do-while
        do {
            System.out.println("\nDaftar Menu:");
            for (int i = 0; i < daftarMenu.size(); i++) {
                System.out.println(daftarMenu.get(i));
            }

            System.out.print("Pilih menu (nomor): ");
            int pilihan = input.nextInt();

            if (pilihan < 1 || pilihan > daftarMenu.size()) {
                System.out.println("Pilihan tidak valid.");
                continue;
            }

            Menu menuDipilih = daftarMenu.get(pilihan - 1);

            System.out.print("Jumlah: ");
            int jumlah = input.nextInt();

            transaksi.addCart(new OrderItem(menuDipilih, jumlah));

            System.out.print("Tambah pesanan lain? (y/n): ");
            lanjut = input.next().charAt(0);
        } while (lanjut == 'y' || lanjut == 'Y');

        transaksi.cetakStruk();
    }
}
