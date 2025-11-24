package AplikasiPemesananTiketBioskop;

import java.time.LocalTime;

public class Tiket {
    private Penonton penonton;
    private Film film;
    private Studio studio;
    private int kursi;
    private LocalTime jamTayang;
    private double harga;

    public Tiket(Penonton penonton, Film film, Studio studio, int kursi, LocalTime jamTayang) {
        this.penonton = penonton;
        this.film = film;
        this.studio = studio;
        this.kursi = kursi;
        this.jamTayang = jamTayang;
        this.harga = hitungHarga();
    }

    private double hitungHarga() {
        double hargaDasar = studio.hitungHarga(film.getHargaDasar());
        if (jamTayang.getHour() < 12) hargaDasar *= 0.9; // Diskon 10% pagi
        return hargaDasar;
    }

    public double getHarga() {
        return harga;
    }

    public Film getFilm() {
        return film;
    }

    public Studio getStudio() {
        return studio;
    }

    @Override
    public String toString() {
        return String.format("""
                🎟️ Tiket [%s | NIK: %s]
                Film: %s
                Studio: %s
                Kursi: %d
                Jam: %s
                Harga: Rp %.0f
                """, penonton.getNama(), penonton.getNik(), film.getJudul(),
                studio.getNamaStudio(), kursi, jamTayang, harga);
    }
}
