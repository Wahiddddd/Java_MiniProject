package SistemReservasiHotel;

public class Reservasi {
    private Pelanggan pelanggan;
    private Kamar kamar;
    private int lamaMalam;

    public Reservasi(Pelanggan pelanggan, Kamar kamar, int lamaMalam) {
        this.pelanggan = pelanggan;
        this.kamar = kamar;
        this.lamaMalam = lamaMalam;
    }

    public double hitungTotalBiaya() {
        return kamar.getHargaPerMalam() * lamaMalam;
    }

    @Override
    public String toString() {
        return pelanggan + " memesan " + kamar.getKodeKamar() + " (" + kamar.getTipeKamar() + ") selama " + lamaMalam +
                " malam - Total: Rp" + hitungTotalBiaya();
    }
}
