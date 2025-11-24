package SistemReservasiHotel;

public class Pelanggan {
    private String nama;
    private String nik;
    private String noHp;

    public Pelanggan(String nama, String nik, String noHp) {
        this.nama = nama;
        this.nik = nik;
        this.noHp = noHp;
    }

    public String getNik() {
        return nik;
    }

    @Override
    public String toString() {
        return nama + " (NIK: " + nik + ", HP: " + noHp + ")";
    }
}

