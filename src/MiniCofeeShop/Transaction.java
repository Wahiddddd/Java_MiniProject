package MiniCofeeShop;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Transaction {
    List<OrderItem> cart;
    private LocalDateTime waktuTransaksi = LocalDateTime.now();

    // Constructor
    public Transaction() {
        this.cart = new ArrayList<>();        // inisialisasi cart agar tidak null
        this.waktuTransaksi = LocalDateTime.now();  // simpan waktu transaksi saat dibuat
    }

    //menambahkan kopi ke cart
    public void addCart(OrderItem item){
        cart.add(item);
    }

    //menambahkan method hitung total tansaksi
    public double hitungTotal(){
        double total = 0;
        //jika kondisi cart masih kosong
        if(cart.isEmpty()){
            System.out.println("Keranjang masih kosong");
        }

        for (OrderItem item : cart){
            total += item.getSubTotal();
        }
        return total;
    }

    public double hitungDiskon(double totalHarga){
        double diskon = 0;
        if (hitungTotal()>= 200000){
            diskon = 0.10; //mendapatkan diskon 10%
        } else if (hitungTotal()>=100000) {
            diskon = 0.05; // mendapatkan diskon 5%
        }
        return totalHarga * diskon;
    }

    //membuat method cetak struk
    public void cetakStruk(){
        System.out.println("--------------------");
        //membuat waktu ordernya
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-mm-yyyy HH,mm,ss");
        System.out.println("Waktu transaksi: " + waktuTransaksi.format(format));
        System.out.println("--------------------");

        for(OrderItem item :cart){
            System.out.println(item);
        }

        double total = hitungTotal();
        double diskon = hitungDiskon(total);
        double bayar = total - diskon;

        System.out.println("--------------------------");
        System.out.println("Total: Rp" + total);
        System.out.println("Diskon: Rp" + diskon);
        System.out.println("Bayar: Rp" + bayar);
        System.out.println("==========================");
        System.out.println("Terima kasih sudah membeli di CoffeeShop!");
    }

}
