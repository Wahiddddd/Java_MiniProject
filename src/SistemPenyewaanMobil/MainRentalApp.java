package SistemPenyewaanMobil;

import java.util.*;

public class MainRentalApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Mobil> daftarMobil = Arrays.asList(
                new Mobil("Honda", "Jazz", 250000, true),
                new Mobil("Suzuki", "Ertiga", 150000, true),
                new Mobil("Honda", "Civic", 300000, true),
                new Mobil("Toyota", "Avanza", 135000, true)
        );

        Set<String> nikTerdaftar = new HashSet<>();
        List<TransaksiSewa> daftarTransaksi = new ArrayList<>();

        while (true) {
            System.out.println("\n=== MENU RENTAL MOBIL ===");
            System.out.println("1. Lihat daftar mobil");
            System.out.println("2. Sewa mobil");
            System.out.println("3. Kembalikan mobil");
            System.out.println("4. Lihat transaksi sewa");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            int input = sc.nextInt();
            sc.nextLine();

            if (input == 1) {
                System.out.println("\n=== DAFTAR MOBIL ===");
                for (Mobil m : daftarMobil) {
                    m.tampilkanInfo();
                }

            } else if (input == 2) {
                System.out.print("Masukkan nama: ");
                String nama = sc.nextLine();
                System.out.print("Masukkan NIK: ");
                String nik = sc.nextLine();

                if (nikTerdaftar.contains(nik)) {
                    System.out.println("❌ NIK sudah digunakan! Harap kembalikan mobil dulu.");
                    continue;
                }

                // tampilkan mobil yang tersedia
                System.out.println("\nPilih mobil yang ingin disewa:");
                for (int i = 0; i < daftarMobil.size(); i++) {
                    Mobil m = daftarMobil.get(i);
                    if (m.isTersedia()) {
                        System.out.println((i + 1) + ". " + m.getTipe() + " (Rp " + m.getHargaSewaPerHari() + "/hari)");
                    }
                }

                System.out.print("Pilihan: ");
                int pilihan = sc.nextInt();
                sc.nextLine();
                Mobil mobilDipilih = daftarMobil.get(pilihan - 1);

                if (!mobilDipilih.isTersedia()) {
                    System.out.println("❌ Mobil sudah disewa orang lain!");
                    continue;
                }

                System.out.print("Masukkan lama sewa (hari): ");
                int lamaSewa = sc.nextInt();
                sc.nextLine();

                Pelanggan p = new Pelanggan(nama, nik);
                TransaksiSewa transaksi = new TransaksiSewa(p, mobilDipilih, lamaSewa);
                daftarTransaksi.add(transaksi);
                nikTerdaftar.add(nik);

                mobilDipilih.setTersedia(false); // mobil tidak tersedia

                System.out.println("\n✅ Transaksi berhasil!");
                transaksi.tampilkanDetailSewa();

            } else if (input == 3) {
                System.out.print("Masukkan NIK pelanggan yang ingin mengembalikan mobil: ");
                String nik = sc.nextLine();

                TransaksiSewa transaksiDikembalikan = null;
                for (TransaksiSewa t : daftarTransaksi) {
                    if (t != null && t.getPelanggan().getNik().equals(nik)) {
                        transaksiDikembalikan = t;
                        break;
                    }
                }

                if (transaksiDikembalikan != null) {
                    transaksiDikembalikan.getMobil().setTersedia(true);
                    nikTerdaftar.remove(nik);
                    daftarTransaksi.remove(transaksiDikembalikan);
                    System.out.println("✅ Mobil telah dikembalikan! Terima kasih.");
                } else {
                    System.out.println("❌ Tidak ditemukan transaksi dengan NIK tersebut.");
                }

            } else if (input == 4) {
                System.out.println("\n=== DAFTAR TRANSAKSI ===");
                if (daftarTransaksi.isEmpty()) {
                    System.out.println("Belum ada transaksi.");
                } else {
                    for (TransaksiSewa t : daftarTransaksi) {
                        t.tampilkanDetailSewa();
                    }
                }

            } else if (input == 5) {
                System.out.println("Terima kasih telah menggunakan layanan rental mobil!");
                break;

            } else {
                System.out.println("❌ Pilihan tidak valid!");
            }
        }

        sc.close();
    }
}
