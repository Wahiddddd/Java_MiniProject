package SistemReservasiHotel;

import java.util.*;

public class Hotel {
    private String namaHotel;
    private List<Kamar> daftarKamar;
    private List<Reservasi> daftarReservasi;
    private Set<String> nikTerdaftar;

    public Hotel(String namaHotel) {
        this.namaHotel = namaHotel;
        this.daftarKamar = new ArrayList<>();
        this.daftarReservasi = new ArrayList<>();
        this.nikTerdaftar = new HashSet<>();
    }

    //method untuk mengatur jumlah kamar dimasing masing tipe
    public void tambahKamar(Kamar kamar) {
        daftarKamar.add(kamar);
    }

    //method untuk menampilkan kamar yang tersedia
    public void tampilkanKamarTersedia() {
        System.out.println("\nKamar yang tersedia:");
        for (Kamar k : daftarKamar) {
            if (k.isTersedia()) {
                System.out.println(k);
            }
        }
    }

    //method untuk mencari kamar yang tersedia berdasarkan tipe
    public Kamar cariKamarTersedia(String tipe) {
        for (Kamar k : daftarKamar) {
            //membuat kondisi jika tipe kamar == tipe && kamar tersedia / = true
            if (k.getTipeKamar().equalsIgnoreCase(tipe) && k.isTersedia()) {
                return k;
            }
        }
        return null;
    }

    //method untuk melakukan reservasi, tapi nik gk boleh sama, dan mengecek kamar kosong
    public void pesanKamar(Pelanggan p, String tipe, int malam) {
        if (nikTerdaftar.contains(p.getNik())) {
            System.out.println("❌ NIK sudah terdaftar, tidak bisa memesan dua kali.");
            return;
        }

        Kamar kamar = cariKamarTersedia(tipe);
        if (kamar == null) {
            System.out.println("❌ Tidak ada kamar " + tipe + " yang tersedia.");
            return;
        }

        kamar.setTersedia(false);
        nikTerdaftar.add(p.getNik());
        Reservasi r = new Reservasi(p, kamar, malam);
        daftarReservasi.add(r);
        System.out.println("✅ Reservasi berhasil: " + r);
    }

    //method untuk menampilkan reservasi
    public void tampilkanReservasi() {
        System.out.println("\nDaftar reservasi:");
        for (Reservasi r : daftarReservasi) {
            System.out.println(r);
        }
    }

    //method untuk menampilkan total pendapatan
    public double totalPendapatan() {
        double total = 0;
        for (Reservasi r : daftarReservasi) {
            total += r.hitungTotalBiaya();
        }
        return total;
    }
}

