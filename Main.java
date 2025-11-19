import java.util.*;

public class Main {
    static ArrayList<Tiket> riwayatPemesanan = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static int counterPesawat = 1;
    static int counterKereta = 1;
    static int counterBus = 1;

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            tampilkanMenuUtama();
            System.out.print("Pilih menu: ");

            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();

                switch (pilihan) {
                    case 1:
                        pesanTiketPesawat();
                        break;
                    case 2:
                        pesanTiketKereta();
                        break;
                    case 3:
                        pesanTiketBus();
                        break;
                    case 4:
                        lihatRiwayatPemesanan();
                        break;
                    case 0:
                        System.out.println("\n╔══════════════════════════════════════════════════════╗");
                        System.out.println("║      Terima kasih telah menggunakan layanan kami!   ║");
                        System.out.println("║             Selamat melakukan perjalanan!           ║");
                        System.out.println("╚══════════════════════════════════════════════════════╝\n");
                        running = false;
                        break;
                    default:
                        System.out.println("Pilihan tidak valid. Silakan coba lagi.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Input tidak valid. Silakan masukkan angka.");
                scanner.nextLine(); 
            }
            if (running && pilihan >= 1 && pilihan <= 4) {
                System.out.println("\n Tekan Enter untuk kembalu ke menu...");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    static void tampilkanMenuUtama() {
        System.out.println("==============================================");
        System.out.println("      SISTEM PEMESANAN TIKT TRANSPORTASI      ");
        System.out.println("==============================================\n");
        System.out.println("1. Pesan Tiket Pesawat");
        System.out.println("2. Pesan Tiket Kereta");
        System.out.println("3. Pesan Tiket Bus");
        System.out.println("4. Lihat Riwayat Pemesanan");
        System.out.println("0. Keluar");
        System.out.println("==============================================");
    }

    static void pesanTiketPesawat() {
        System.out.println("\n==============================================");
        System.out.println("         PEMESANAN TIKET PESAWAT              ");
        System.out.println("==============================================");

        String kodeTiket = "PSW" + String.format("%03d", counterPesawat++);
        System.out.print("Nama Pemesan: ");
        String namaPemesan = scanner.nextLine();
        System.out.print("Tanggal Keberangkatan (DD-MM-YYYY): ");
        String tanggal = scanner.nextLine();
        System.out.println("Kota Asal:");
        String asal = scanner.nextLine();
        System.out.println("Kota Tujuan:");
        String tujuan = scanner.nextLine();
        double harga = hitungHargaPesawat(asal, tujuan);
        System.out.print("Maskapai: ");
        String maskapai = scanner.nextLine();
        System.out.print("Nomor Kursi: ");
        String nomorKursi = scanner.nextLine();
        System.out.print("Berat Bagasi (kg): ");
        double bagasi = scanner.nextDouble();
        scanner.nextLine();
        String gate = generateGate();
        TiketPesawat tiketPesawat = new TiketPesawat(kodeTiket, namaPemesan, tanggal, harga, asal, tujuan, maskapai, nomorKursi, bagasi, gate);
        riwayatPemesanan.add(tiketPesawat);

        System.out.println("\nTiket Pesawat berhasil dipesan!");
        System.out.println("Kode Tiket Anda: " + kodeTiket);
        tiketPesawat.tampilkanInfo();
        tiketPesawat.checkBagasi();
    }

    static void pesanTiketKereta() {
        System.out.println("\n==============================================");
        System.out.println("         PEMESANAN TIKET KERETA               ");
        System.out.println("==============================================");

        String kodeTiket = "KRT" + String.format("%03d", counterKereta++);
        System.out.print("Nama Pemesan: ");
        String namaPemesan = scanner.nextLine();
        System.out.print("Tanggal Keberangkatan (DD-MM-YYYY): ");
        String tanggal = scanner.nextLine();
        System.out.println("Stasiun Asal:");
        String asal = scanner.nextLine();
        System.out.println("Stasiun Tujuan:");
        String tujuan = scanner.nextLine();
        System.out.println("\nPilih Kelas: ");
        System.out.println("[1] Ekonomi");
        System.out.println("[2] Bisnis");
        System.out.println("[3] Eksekutif");
        System.out.println("Pilihan: ");
        int pilihKelas = scanner.nextInt();
        scanner.nextLine();

        String kelas;
        double harga;
        switch (pilihanKelas) {
            case 3:
                kelas = "Eksekutif";
                harga = hitungHargaKereta(asal, tujuan, 2.0);
            case 2:
                kelas = "Bisnis";
                harga = hitungHargaKereta(asal, tujuan, 1.5);
            default:
                kelas = "Ekonomi";
                harga = hitungHargaKereta(asal, tujuan, 1.0);
        }

        String gerbong = "G" + (int)(Math.random() * 10 + 1);
        String kursi = (int)(Math.random() * 50 + 1) + "A";

        TiketKereta tiket = new TiketKereta(kodeTiket, namaPemesan, tanggal, harga, asal, tujuan, kelas, gerbong, kursi);

        riwayatPemesanan.add(tiketKereta);
    
        System.out.println("\nTiket Kereta berhasil dipesan!");
        System.out.println("Kode Tiket Anda: " + kodeTiket);
        tiketKereta.tampilkanInfo();
        tiketKereta.pilihMakanan();
    }

    static void pesanTiketBus() {
        System.out.println("\n==============================================");
        System.out.println("           PEMESANAN TIKET BUS                ");
        System.out.println("==============================================");

        String kodeTiket = "BUS" + String.format("%03d", counterBus++);
        System.out.print("Nama Pemesan: ");
        String namaPemesan = scanner.nextLine();
        System.out.print("Tanggal Keberangkatan (DD-MM-YYYY): ");
        String tanggal = scanner.nextLine();
        System.out.println("Terminal Asal:");
        String asal = scanner.nextLine();
        System.out.println("Terminal Tujuan:");
        String tujuan = scanner.nextLine();
        System.out.println("\nFasilitas Bus: ");
        System.out.println("[1] Non-AC");
        System.out.println("[2] AC");
        System.out.println(("[3] Sleeper"));
        System.out.print("Pilihan: ");
        int pilihFasilitas = scanner.nextInt();
        scanner.nextLine();

        String fasilitas;
        double harga;
        switch (pilihFasilitas) {
            case 3:
                fasilitas = "Sleeper";
                harga = hitungHargaBus(asal, tujuan, 1.8);
                break;
            case 2:
                fasilitas = "AC";
                harga = hitungHargaBus(asal, tujuan, 1.5);
                break;
            default:
                fasilitas = "Non-AC";
                harga = hitungHargaBus(asal, tujuan, 1.0);
                break;
        }

        String armada = "Bus " + (int)(Math.random() * 9000 + 1000);
        String kursi = (int)(Math.random() * 40 + 1) + "B";
        TiketBus tiketBus = new TiketBus(kodeTiket, namaPemesan, tanggal, harga, asal, tujuan, fasilitas, armada, kursi);
        riwayatPemesanan.add(tiketBus);

        System.out.println("\nTiket Bus berhasil dipesan!");
        System.out.println("Kode Tiket Anda: " + kodeTiket);
        tiketBus.tampilkanInfo();
        tiketBus.checkFasilitas();
    }

    static void lihatRiwayatPemesanan() {
        System.out.println("\n==============================================");
        System.out.println("         RIWAYAT PEMESANAN TIKET              ");
        System.out.println("==============================================");

        if (riwayatPemesanan.isEmpty()) {
            System.out.println("Belum ada riwayat pemesanan tiket.");
            return;
        } 
        System.out.println("Total Pemesananan: " + riwayatPemesanan.size() + "\n");
        System.out.println("==============================================");

        double totalPendapatan = 0;
        for (int i = 0; i < riwayatPemesanan.size(); i++) {
            Tiket tiket = riwayatPemesanan.get(i);
            String icon = getIconTiket(tiket.getJenisTiket());

            System.out.printf("[%d] %s %-15s | %-20s | Rp %,15.0f\n", i+1, icon, tiket.getKodeTiket(), tiket.getNamaPemesan(), tiket.hitungHargaFinal());
            
            totalPendapatan += tiket.hitungHargaTotal();
        }

        System.out.println("==============================================");
        System.out.printf("Total Pendapatan: Rp %,15.0f\n", totalPendapatan);
        System.out.println();

        System.out.print("Lihat detail tiket? (ketik nomor atau 0 untuk kembali): ");
        try {
            int pilih = scanner.nextInt();
            scanner.nextLine();
            
            if (pilih > 0 && pilih <= riwayatPemesanan.size()) {
                Tiket tiket = riwayatPemesanan.get(pilih - 1);
                
                if (tiket instanceof TiketPesawat) {
                    ((TiketPesawat) tiket).tampilkanInfo();
                } else if (tiket instanceof TiketKereta) {
                    ((TiketKereta) tiket).tampilkanInfo();
                } else if (tiket instanceof TiketBus) {
                    ((TiketBus) tiket).tampilkanInfo();
                }
                System.out.print("\nTekan Enter untuk kembali...");
                scanner.nextLine();
            }
        } catch (Exception e) {
            System.out.println("Input tidak valid!");
            scanner.nextLine();
        }
    }

    static double hitungHargaPesawat(String asal, String tujuan) {
        int jarak = Math.abs(asal.hashCode() % 1000 + tujuan.hashCode() % 1000);
        return 500000 + (jarak * 1000);
    }

    static double hitungHargaKereta(String asal, String tujuan, double multiplier) {
        int jarak = Math.abs(asal.hashCode() % 500 + tujuan.hashCode() % 500);
        return (150000 + (jarak * 500)) * multiplier;
    }
    
    static double hitungHargaBus(String asal, String tujuan, double multiplier) {
        int jarak = Math.abs(asal.hashCode() % 400 + tujuan.hashCode() % 400);
        return (100000 + (jarak * 400)) * multiplier;
    }

    static String generateGate() {
        char huruf = (char)('A' + (int)(Math.random() * 6));
        int nomor = (int)(Math.random() * 20 + 1);
        return huruf + String.valueOf(nomor);
    }

    static String getIconTiket(String jenisTiket) {
        switch (jenisTiket) {
            case "Pesawat":
                return "✈️";
            case "Kereta":
                return "🚆";
            case "Bus":
                return "🚌";
            default:
                return "";
        }
    }
}