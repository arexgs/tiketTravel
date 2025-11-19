class TiketBus extends Tiket {
    private String nomorArmada;
    private String nomorKursi;
    private String fasilitas;

    public TiketBus(String kodeTiket, String namaPemesan, String tanggal, double harga, String asal, String tujuan, String nomorArmada, String nomorKursi, String fasilitas) {
        super(kodeTiket, namaPemesan, tanggal, harga, asal, tujuan);
        this.nomorArmada = nomorArmada;
        this.nomorKursi = nomorKursi;
        this.fasilitas = fasilitas;
    }

    public void tampilkanInfo() {
        System.out.println("======================================");
        System.out.println("        TIKET BUS ANTAR KOTA          ");
        System.out.println("======================================");
        super.tampilkanInfo();
        System.out.println("Nomor Armada: " + nomorArmada);
        System.out.println("Nomor Kursi: " + nomorKursi);
        System.out.println("Fasilitas: " + fasilitas);
        System.out.println("Pajak (8%): Rp " + String.format("%, .0f", harga * 0.08));
        System.out.println("----------------------------------------");
        System.out.println("TOTAL BAYAR: Rp" + String.format("%, .0f", hitungHargaAkhir()));
        System.out.println("======================================");
    }

    public void CekFasilitas() {
        System.out.println("\n Cek Fasilitas untuk " + namaPemesan);
        System.out.println("Fasilitas yang didapatkan: " + fasilitas);
        if (fasilitas.equalsIgnoreCase("Sleeper")) {
            System.out.println("- Tempat Tidur");
            System.out.println("- AC & Toilet");
            System.out.println("- WiFi & Charging Port");
            System.out.println("- Snack & Minuman");
        } else if (fasilitas.equalsIgnoreCase("Executive")) {
            System.out.println("- Kursi Reclining");
            System.out.println("- AC");
            System.out.println("- Snack & Minuman");
        } else {
            System.out.println("- Kursi Biasa");
        }
    }

    @Override
    public String getJenisTiket() {
        return "Bus";
    }
}
