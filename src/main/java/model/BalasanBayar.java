package model;

public class BalasanBayar {

    private boolean berhasil;
    private String pesan;
    private double kembalian;
    private Transaction dataTransaksi;

    public boolean isBerhasil() {
        return berhasil;
    }

    public String getPesan() {
        return pesan;
    }

    public double getKembalian() {
        return kembalian;
    }

    public Transaction getDataTransaksi() {
        return dataTransaksi;
    }
}
