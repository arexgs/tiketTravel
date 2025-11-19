class TiketPesawat extends Tiket {
    private String maskapai;
    private String nomorKursi;
    private String bagasi;
    private String gate;

    public TiketPesawat(String kodeTiket, String namaPemesan, String tanggal, double harga, String asal, String tujuan, String maskapai, String nomorKursi, double bagasi, String gate) {
        super(kodeTiket,  namaPemesan, tanggal, harga, asal, tujuan);
        this.maskapai = maskapai;
        this.nomorKursi = nomorKursi;
        this.bagasi = bagasi + " kg";
        this.gate = gate;
    }
    public void tampilkanInfo() {
        System.out.println("======================================");
        System.out.println("    TIKET PESAWAT - BOARDING PASS     ");
        System.out.println("======================================");
        super.tampilkanInfo();
        System.out.println("Maskapai: " + maskapai);
        System.out.println("Nomor Kursi: " + nomorKursi);
        System.out.println("Bagasi: " + bagasi + " kg");
        System.out.println("Gate: " + gate);
        System.out.println("Pajak (10%): Rp " + String.format("%, .0f", harga * 0.10));
        System.out.println("----------------------------------------");
        System.out.println("TOTAL BAYAR: Rp" + String.format("%, .0f", hitungHargaAkhir()));
        System.out.println("======================================");
    }   

    public void checkBagasi() {
        System.out.println("\n Pengecekan Bagasi untuk " + namaPemesan);
        if (bagasi <= 20) {
            System.out.println("Bagasi Anda (" + bagasi + " kg) sesuai batas gratis.");
        } else {
            double kelebihan = bagasi - 20;
            double biayaTambahan = kelebihan * 50000;
            System.out.println("Bagasi Anda (" + bagasi + " kg) melebihi batas gratis.");
            System.out.println("Kelebihan: " + kelebihan + " kg");
            System.out.println("Biaya Tambahan: Rp " + String.format("%, .0f", biayaTambahan));
        }
    }
    @Override
    public String getJenisTiket() {
        return "Pesawat";
    }
}