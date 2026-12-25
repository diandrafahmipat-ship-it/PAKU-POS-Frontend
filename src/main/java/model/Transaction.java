package model;

public class Transaction {

    private int id;
    private String waktuTransaksi;
    private String rincianItem;
    private String metodeBayar;
    private double totalHarga;

    public Transaction() {
    }

    public Transaction(int id, String waktuTransaksi, String rincianItem, String metodeBayar, double totalHarga) {
        this.id = id;
        this.waktuTransaksi = waktuTransaksi;
        this.rincianItem = rincianItem;
        this.metodeBayar = metodeBayar;
        this.totalHarga = totalHarga;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getWaktuTransaksi() {
        return waktuTransaksi;
    }

    public void setWaktuTransaksi(String waktuTransaksi) {
        this.waktuTransaksi = waktuTransaksi;
    }

    public String getRincianItem() {
        return rincianItem;
    }

    public void setRincianItem(String rincianItem) {
        this.rincianItem = rincianItem;
    }

    public String getMetodeBayar() {
        return metodeBayar;
    }

    public void setMetodeBayar(String metodeBayar) {
        this.metodeBayar = metodeBayar;
    }

    public double getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(double totalHarga) {
        this.totalHarga = totalHarga;
    }
}
