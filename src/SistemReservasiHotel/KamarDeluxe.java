package SistemReservasiHotel;

public class KamarDeluxe extends Kamar {

    public KamarDeluxe(String kodeKamar) {
        super(kodeKamar, "Deluxe", 500000.0);
    }

    @Override
    public double getHargaPerMalam() {
        return super.getHargaPerMalam() * 1.15; // pajak 15%
    }
}
