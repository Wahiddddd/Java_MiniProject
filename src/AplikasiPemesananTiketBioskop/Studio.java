package AplikasiPemesananTiketBioskop;

import java.util.*;

/*
class studio adalah tempat untuk menenton film. ada 3 studio yaitu reguler, premium, dan vip.
di class studio menampung properti namaStudio, harga masing masing studio, dan Map untuk
mengelola kursi tersedia, jika sudah di boking orang maka tidak bisa diboking lagi
 */

public abstract class Studio {
    protected String namaStudio;
    protected double faktorHarga;
    protected Map<String, Set<Integer>> kursiTersedia = new HashMap<>();

    public Studio(String namaStudio, double faktorHarga) {
        this.namaStudio = namaStudio;
        this.faktorHarga = faktorHarga;
    }

    public String getNamaStudio() { return namaStudio; }

    // Inisialisasi kursi untuk jam tayang
    public void buatJadwal(String jam, int totalKursi) {
        kursiTersedia.putIfAbsent(jam, new HashSet<>());
        for (int i = 1; i <= totalKursi; i++) {
            kursiTersedia.get(jam).add(i);
        }
    }

    public boolean isKursiTersedia(String jam, int kursi) {
        return kursiTersedia.containsKey(jam) && kursiTersedia.get(jam).contains(kursi);
    }

    public void pesanKursi(String jam, int kursi) {
        kursiTersedia.get(jam).remove(kursi);
    }

    public void tampilkanKursi(String jam) {
        if (!kursiTersedia.containsKey(jam)) {
            System.out.println("Tidak ada jadwal tayang jam " + jam);
        } else {
            System.out.println("Kursi tersedia di " + namaStudio + " jam " + jam + ": " + kursiTersedia.get(jam));
        }
    }

    public double hitungHarga(double hargaDasar) {
        return hargaDasar * faktorHarga;
    }
}