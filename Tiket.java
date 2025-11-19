import java.util.*;
import java.util.Scanner;

class Tiket {
    protected String kodeTiket;
    protected String namaPemesan;
    protected String tanggal;
    protected double harga;
    protected String asal;
    protected String tujuan;

    public Tiket(String kodeTiket, String namaPemesan, String tanggal, double harga, String asal, String tujuan) {
        this.kodeTiket = kodeTiket;
        this.namaPemesan = namaPemesan;
        this.tanggal = tanggal;
        this.harga = harga;
        this.asal = asal;
        this.tujuan = tujuan;
    }

    public void tampilkanInfo() {
        System.out.println(("Kode Tiket: " + kodeTiket));
        System.out.println("Nama Pemesan: " + namaPemesan);
        System.out.println("Tanggal: " + tanggal);  
        System.out.println("Harga: " + harga);
        System.out.println("Asal: " + asal);
        System.out.println("Tujuan: " + tujuan);
    }
    public double hitungHargaAkhir() {
        double pajak = harga * 0.10;
        return harga + pajak;
    }

    public String getKodeTiket() {
        return kodeTiket;
    }

    public String getNamaPemesan() {
        return namaPemesan;
    }

    public String getJenisTiket() {
        return "Tiket";
    }
}