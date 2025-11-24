package SistemReservasiHotel;

public class Kamar {
    private String kodeKamar;
    private String tipeKamar;
    private double hargaPerMalam;
    private boolean tersedia;

    public Kamar(String kodeKamar, String tipeKamar, double hargaPerMalam) {
        this.kodeKamar = kodeKamar;
        this.tipeKamar = tipeKamar;
        this.hargaPerMalam = hargaPerMalam;
        this.tersedia = true;
    }

    public String getKodeKamar() {
        return kodeKamar;
    }

    public String getTipeKamar() {
        return tipeKamar;
    }

    public double getHargaPerMalam() {
        return hargaPerMalam;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }

    @Override
    public String toString() {
        return kodeKamar + " (" + tipeKamar + ") - Rp" + hargaPerMalam;
    }
}
