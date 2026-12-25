package model;

public class Product {

    private int id;
    private String namaMenu;
    private double hargaSatuan;

    public Product() {
    }

    public Product(int id, String namaMenu, double hargaSatuan) {
        this.id = id;
        this.namaMenu = namaMenu;
        this.hargaSatuan = hargaSatuan;
    }

    public int getId() {
        return id;
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }
}
