package SistemReservasiHotel;

import java.util.Scanner;

public class ReservasiHotelApp {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Hotel hotel = new Hotel("Hotel GPT Resort");

        // Tambahkan kamar
        for (int i = 1; i <= 20; i++) hotel.tambahKamar(new KamarStandard("STD-" + i));
        for (int i = 1; i <= 10; i++) hotel.tambahKamar(new KamarDeluxe("DLX-" + i));
        for (int i = 1; i <= 8; i++) hotel.tambahKamar(new KamarSuite("STE-" + i));

        while (true) {
            System.out.println("\n===== SISTEM RESERVASI HOTEL =====");
            System.out.println("1. Pesan kamar");
            System.out.println("2. Lihat kamar tersedia");
            System.out.println("3. Lihat semua reservasi");
            System.out.println("4. Total pendapatan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            int pilih = in.nextInt();
            in.nextLine();

            if (pilih == 0) break;

            switch (pilih) {
                case 1:
                    System.out.print("Masukkan nama: ");
                    String nama = in.nextLine();
                    System.out.print("Masukkan NIK: ");
                    String nik = in.nextLine();
                    System.out.print("Masukkan no HP: ");
                    String hp = in.nextLine();
                    Pelanggan p = new Pelanggan(nama, nik, hp);

                    System.out.print("Pilih tipe kamar (Standard/Deluxe/Suite): ");
                    String tipe = in.nextLine();
                    System.out.print("Berapa malam: ");
                    int malam = in.nextInt();

                    hotel.pesanKamar(p, tipe, malam);
                    break;

                case 2:
                    hotel.tampilkanKamarTersedia();
                    break;

                case 3:
                    hotel.tampilkanReservasi();
                    break;

                case 4:
                    System.out.println("💰 Total pendapatan hotel: Rp" + hotel.totalPendapatan());
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        in.close();
    }
}
