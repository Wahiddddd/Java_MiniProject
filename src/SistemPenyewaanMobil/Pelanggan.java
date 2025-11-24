package SistemPenyewaanMobil;

public class Pelanggan {
    private String nama;
    private String nik;

    public Pelanggan(String nama, String nik){
        this.nama = nama;
        this.nik = nik;
    }

    //membuat getter setter
    public String getNama(){
        return nama;
    }

    public void setNama(String nama){
        this.nama = nama;
    }

    public String getNik(){
        return nik;
    }

    public void setNik(String nik) {
        this.nik = nik;
    }

    @Override
    public String toString(){
        return nama + " | " + nik;
    }
}
