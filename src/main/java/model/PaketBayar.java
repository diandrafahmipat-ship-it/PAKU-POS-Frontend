package model;

public class PaketBayar {

    private String waktuTransaksi;
    private String rincianItem;
    private String metodeBayar;
    private double totalHarga;
    private double uangDiterima;

    public PaketBayar(String waktuTransaksi, String rincianItem, String metodeBayar, double totalHarga, double uangDiterima) {
        this.waktuTransaksi = waktuTransaksi;
        this.rincianItem = rincianItem;
        this.metodeBayar = metodeBayar;
        this.totalHarga = totalHarga;
        this.uangDiterima = uangDiterima;
    }
}
