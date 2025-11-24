package SistemKasirTokoPOSSystem;

import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CashierSystem {
    private List<Product> daftarProduk = new ArrayList<>();
    private List<TransactionItem> keranjang = new ArrayList<>();
    private Scanner scan = new Scanner(System.in);

    public void tambahProduk(int id, String name, double price){
        daftarProduk.add(new Product(id, name, price));
    }

    public void tampilkanProduk(){
        System.out.println("\n=== Daftar Produk ===");
        for (Product p : daftarProduk){
            System.out.println(p);
        }
    }

    public void tambahKeKeranjang(){
        tampilkanProduk();
        System.out.println("Masukan id: ");
        int id = scan.nextInt();
        System.out.println("Masukan jumlah: ");
        int qty = scan.nextInt();

        for(Product p : daftarProduk){
            if(p.getId() == id){
                keranjang.add(new TransactionItem(p, qty));
                System.out.println(p.getName() +" berhasil ditambahkan ke keranjang");
                return;
            }
        }
        System.out.println("Produk tidak ditemukan di daftar produk");
    }

    public void cetakVoid(){
        //make a condition cart is empty
        if (keranjang.isEmpty()){
            System.out.println("Produk masih kosong");
        }

        //print transaction time
        System.out.println("\n=== Struk Pembilian ===");
        LocalDateTime waktuSekarang = LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-mm-yyyy HH:mm:ss");
        System.out.println("Waktu transaksi : " + waktuSekarang.format(format));
        System.out.println("--------------------------------");

        //tampilin semua yang ada di keranjang dan total harga
        double total = 0;
        for (TransactionItem item : keranjang){
            System.out.println(item.product.getName() + item.quantity + " = " + item.getSubTotal());
            total += item.getSubTotal();
        }

        //hitung diskon otomatis
        double diskon = 0;
        if (total >= 100_000){
            diskon = 0.10; //diskon 10%
        }else if(total >= 50000){
            diskon = 0.05; //diskon 5%
        }

        double potongan = total * diskon;
        double totalAkhir = total - potongan;

        //buat tampilan struct bawah
        System.out.println("-----------------------");
        System.out.println("Subtotal : " + total);
        System.out.println("Diskon (" + (int)(diskon*100) + "%): Rp. " + potongan);
        System.out.println("Total Akhir : Rp. " + totalAkhir);
        System.out.println("Bayar : Rp. ");
        double bayar = scan.nextDouble();
        if (bayar >= totalAkhir){
            System.out.println("Kembalian: Rp. " + (bayar - totalAkhir));
        }else{
            System.out.println("Uang pembayaran kurang: Rp. "+ (totalAkhir-bayar));
        }
        System.out.println("=========================");


    }
}
