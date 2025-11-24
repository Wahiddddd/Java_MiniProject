package SistemPenyewaanMobil;

public class TransaksiSewa {
    private Pelanggan pelanggan;
    private Mobil mobil;
    private int lamaSewa;
    private double totalBiaya;

    public TransaksiSewa(Pelanggan pelanggan, Mobil mobil, int lamaSewa) {
        this.pelanggan = pelanggan;
        this.mobil = mobil;
        this.lamaSewa = lamaSewa;
        this.totalBiaya = hitungTotalBiaya();
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public Mobil getMobil() {
        return mobil;
    }

    public int getLamaSewa() {
        return lamaSewa;
    }

    public double hitungTotalBiaya() {
        return mobil.getHargaSewaPerHari() * lamaSewa;
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public void tampilkanDetailSewa() {
        System.out.println(String.format(
                "👤 %s | Mobil: %s | Tipe: %s | Rp %.0f/hari | Lama: %d hari | Total: Rp %.0f",
                pelanggan.getNama(),
                mobil.getMerek(),
                mobil.getTipe(),
                mobil.getHargaSewaPerHari(),
                lamaSewa,
                totalBiaya
        ));
    }
}
