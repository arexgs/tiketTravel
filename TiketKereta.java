class TiketKereta extends Tiket {
    private String nomorGerbong;
    private String nomorKursi;
    private String kelasKereta;

    public TiketKereta(String kodeTiket, String namaPemesan, String tanggal, double harga, String asal, String tujuan, String nomorGerbong, String nomorKursi, String kelasKereta) {
        super(kodeTiket,  namaPemesan, tanggal, harga, asal, tujuan);
        this.nomorGerbong = nomorGerbong;
        this.nomorKursi = nomorKursi;
        this.kelasKereta = kelasKereta;
    }

    public void tampilkanInfo() {
        System.out.println("======================================");
        System.out.println("      TIKET KERETA - BOARDING PASS     ");
        System.out.println("======================================");
        super.tampilkanInfo();
        System.out.println("Nomor Gerbong: " + nomorGerbong);
        System.out.println("Nomor Kursi: " + nomorKursi);
        System.out.println("Kelas Kereta: " + kelasKereta);
        System.out.println("Pajak (5%): Rp " + String.format("%, .0f", harga * 0.05));
        System.out.println("----------------------------------------");
        System.out.println("TOTAL BAYAR: Rp" + String.format("%, .0f", hitungHargaAkhir()));
        System.out.println("======================================");
    }

    public void pilihMakanan() {
        System.out.println("\n Pilihan Makanan untuk " + namaPemesan);
        System.out.println("Kelas " + kelasKereta + "cAnda mendapatkan: ");
        if (kelasKereta.equalsIgnoreCase("Eksekutif")) {
            System.out.println("- Nasi Goreng Spesial");
            System.out.println("- Jus Buah/Teh/Kopi/Air Mineral");
        } else if (kelasKereta.equalsIgnoreCase("Bisnis")) {
            System.out.println("- Sandwich Ayam");
            System.out.println("- Teh/Kopi/Air Mineral");
        } else {
            System.out.println("- Roti Bakar");
            System.out.println("- Air Mineral");
        }
    }
    @Override
    public String getJenisTiket() {
        return "Kereta";
    }
}