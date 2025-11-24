package SistemReservasiHotel;

public class KamarSuite extends Kamar {

    public KamarSuite(String kodeKamar) {
        super(kodeKamar, "Suite", 800000.0);
    }

    @Override
    public double getHargaPerMalam() {
        return super.getHargaPerMalam() * 1.2; // pajak 20%
    }
}
