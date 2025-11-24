package AplikasiPemesananTiketBioskop;

//buat class film digunakan untuk object film dan nantinya akan ditampung disuatu list
public class Film {
    private String judul;
    private String genre;
    private int durasi;
    private double hargaDasar;

    public Film(String judul, String genre, int durasi, double hargaDasar) {
        this.judul = judul;
        this.genre = genre;
        this.durasi = durasi;
        this.hargaDasar = hargaDasar;
    }

    public String getJudul() { return judul; }
    public String getGenre() { return genre; }
    public int getDurasi() { return durasi; }
    public double getHargaDasar() { return hargaDasar; }

    @Override
    public String toString() {
        return judul + " (" + genre + ", " + durasi + " menit)";
    }
}




