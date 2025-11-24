package AplikasiPemesananTiketBioskop;

public class Penonton {
    private String nama;
    private String nik;

    public Penonton(String nama, String nik) {
        this.nama = nama;
        this.nik = nik;
    }

    public String getNama() { return nama; }
    public String getNik() { return nik; }
}


