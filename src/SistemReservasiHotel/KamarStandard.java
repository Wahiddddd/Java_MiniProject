package SistemReservasiHotel;

public class KamarStandard extends Kamar {

    public KamarStandard(String kodeKamar) {
        super(kodeKamar, "Standard", 300000.0);
    }

    @Override
    public double getHargaPerMalam() {
        return super.getHargaPerMalam() * 1.1; // pajak 10%
    }
}

