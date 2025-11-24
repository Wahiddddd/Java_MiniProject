package SistemPenyewaanMobil;

public class Mobil {
    private String merek;
    private String tipe;
    private double hargaSewaPerHari;
    private boolean tersedia;

    public Mobil(String merek, String tipe, double hargaSewaPerHari, boolean tersedia){
        this.merek = merek;
        this.tipe = tipe;
        this.hargaSewaPerHari = hargaSewaPerHari;
        this.tersedia = true;
    }

    public String getMerek(){
        return merek;
    }

    public String getTipe(){
        return tipe;
    }

    public double getHargaSewaPerHari(){
        return hargaSewaPerHari;
    }

    public boolean isTersedia(){
        return tersedia;
    }

    public void setTersedia(boolean status) {
        this.tersedia = status;
    }

    public void tampilkanInfo() {
        System.out.println(merek + " (" + tipe + ") - Rp " + hargaSewaPerHari + " per hari - " +
                (tersedia ? "Tersedia ✅" : "Disewa ❌"));
    }

    @Override
    public String toString(){
        return merek + ", " + tipe + ", harga sewa per hari : Rp. " + hargaSewaPerHari +
                " tersedia: " + tersedia;
    }
}
