package AplikasiPemesananTiketBioskop;

import java.time.LocalTime;
import java.util.*;

public class MainBioskopApp {
    public static void main(String[] args) {
        //add film
        Scanner sc = new Scanner(System.in);
        List<Film> daftarFilm = Arrays.asList(
                new Film("Avengers: Endgame", "Action", 150, 50000),
                new Film("Frozen 2", "Animation", 120, 40000),
                new Film("Interstellar", "Sci-Fi", 180, 55000)
        );

        // Studio
        StudioReguler reguler = new StudioReguler();
        StudioPremium premium = new StudioPremium();
        StudioVIP vip = new StudioVIP();

        // Jadwal tayang dan kursi
        List<String> jamTayang = Arrays.asList("09:00", "13:00", "17:00");
        for (String jam : jamTayang) {
            reguler.buatJadwal(jam, 10);
            premium.buatJadwal(jam, 8);
            vip.buatJadwal(jam, 5);
        }

        // Data pemesanan
        List<Tiket> semuaTiket = new ArrayList<>();
        Set<String> nikTerdaftar = new HashSet<>();

        // Data laporan
        Map<String, Double> pendapatanPerFilm = new HashMap<>();
        Map<String, Double> pendapatanPerStudio = new HashMap<>();
        double totalPendapatan = 0;

        while (true) {
            System.out.println("\n🎬=== MENU BIOSKOP ===");
            System.out.println("1. Pesan Tiket");
            System.out.println("2. Lihat Semua Tiket");
            System.out.println("3. Lihat Kursi Tersedia");
            System.out.println("4. Keluar");
            System.out.println("5. Laporan Pendapatan");
            System.out.print("Pilih menu: ");
            int menu = sc.nextInt();
            sc.nextLine();

            if (menu == 1) {
                System.out.print("Masukkan nama: ");
                String nama = sc.nextLine();
                System.out.print("Masukkan NIK: ");
                String nik = sc.nextLine();

                if (nikTerdaftar.contains(nik)) {
                    System.out.println("❌ NIK sudah digunakan!");
                    continue;
                }

                System.out.println("\nPilih Film:");
                for (int i = 0; i < daftarFilm.size(); i++) {
                    System.out.println((i + 1) + ". " + daftarFilm.get(i));
                }
                System.out.print("Pilihan: ");
                Film film = daftarFilm.get(sc.nextInt() - 1);
                sc.nextLine();

                System.out.println("\nPilih Studio:");
                System.out.println("1. Reguler");
                System.out.println("2. Premium");
                System.out.println("3. VIP");
                int ps = sc.nextInt();
                sc.nextLine();
                Studio studio = (ps == 1) ? reguler : (ps == 2) ? premium : vip;

                System.out.println("\nPilih Jam Tayang:");
                for (int i = 0; i < jamTayang.size(); i++) {
                    System.out.println((i + 1) + ". " + jamTayang.get(i));
                }
                String jam = jamTayang.get(sc.nextInt() - 1);
                sc.nextLine();

                studio.tampilkanKursi(jam);
                System.out.print("Pilih kursi: ");
                int kursi = sc.nextInt();
                sc.nextLine();

                if (!studio.isKursiTersedia(jam, kursi)) {
                    System.out.println("❌ Kursi sudah dipesan!");
                    continue;
                }

                Penonton p = new Penonton(nama, nik);
                Tiket tiket = new Tiket(p, film, studio, kursi, LocalTime.parse(jam));
                semuaTiket.add(tiket);
                studio.pesanKursi(jam, kursi);
                nikTerdaftar.add(nik);

                // Tambahkan ke laporan
                pendapatanPerFilm.merge(film.getJudul(), tiket.getHarga(), Double::sum);
                pendapatanPerStudio.merge(studio.getNamaStudio(), tiket.getHarga(), Double::sum);
                totalPendapatan += tiket.getHarga();

                System.out.println("\n✅ Tiket berhasil dipesan!");
                System.out.println(tiket);

            } else if (menu == 2) {
                if (semuaTiket.isEmpty()) System.out.println("Belum ada tiket.");
                else semuaTiket.forEach(System.out::println);

            } else if (menu == 3) {
                System.out.println("\nLihat Kursi Berdasarkan Jam:");
                for (String jam : jamTayang) {
                    reguler.tampilkanKursi(jam);
                    premium.tampilkanKursi(jam);
                    vip.tampilkanKursi(jam);
                    System.out.println();
                }

            } else if (menu == 5) {
                System.out.println("\n📊 LAPORAN PENDAPATAN BIOSKOP");
                System.out.println("-------------------------------");
                System.out.println("💰 Pendapatan per Film:");
                pendapatanPerFilm.forEach((judul, total) ->
                        System.out.println("   - " + judul + ": Rp " + total));

                System.out.println("\n🏛️ Pendapatan per Studio:");
                pendapatanPerStudio.forEach((nama, total) ->
                        System.out.println("   - " + nama + ": Rp " + total));

                System.out.println("\n💵 Total Pendapatan Keseluruhan: Rp " + totalPendapatan);
                System.out.println("-------------------------------");

            } else if (menu == 4) {
                System.out.println("Terima kasih telah menggunakan sistem bioskop!");
                break;
            }
        }
        sc.close();
    }
}
