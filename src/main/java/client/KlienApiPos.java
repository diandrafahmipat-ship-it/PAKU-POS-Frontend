package client;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import model.BalasanBayar;
import model.PaketBayar;
import model.Product;
import model.Transaction;

public class KlienApiPos {

    private static final String ALAMAT_SERVER = "http://localhost:8080/api";
    private final HttpClient pengirimHttp;
    private final Gson pengolahJson;

    public KlienApiPos() {
        this.pengirimHttp = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();
        this.pengolahJson = new Gson();
    }

    public List<Product> ambilDaftarMenu(String kataKunci) {
        try {
            String tautan = ALAMAT_SERVER + "/katalog";
            if (kataKunci != null && !kataKunci.trim().isEmpty()) {
                String kunciAman = URLEncoder.encode(kataKunci.trim(), StandardCharsets.UTF_8);
                tautan = tautan + "?cari=" + kunciAman;
            }

            HttpRequest permintaan = HttpRequest.newBuilder()
                    .uri(URI.create(tautan))
                    .timeout(Duration.ofSeconds(10))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> balasan = pengirimHttp.send(permintaan, HttpResponse.BodyHandlers.ofString());
            if (balasan.statusCode() == 200) {
                Type tipeDaftar = new TypeToken<List<Product>>() {
                }.getType();
                List<Product> hasil = pengolahJson.fromJson(balasan.body(), tipeDaftar);
                return hasil != null ? hasil : new ArrayList<>();
            }
        } catch (IOException | InterruptedException ex) {
            System.out.println("Gagal mengambil daftar menu dari server backend, pastikan Spring Boot sudah jalan : " + ex.getMessage());
        }
        return new ArrayList<>();
    }

    public BalasanBayar kirimPembayaran(PaketBayar paket) {
        try {
            String isiJson = pengolahJson.toJson(paket);
            HttpRequest permintaan = HttpRequest.newBuilder()
                    .uri(URI.create(ALAMAT_SERVER + "/transaksi/bayar"))
                    .timeout(Duration.ofSeconds(10))
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(isiJson))
                    .build();

            HttpResponse<String> balasan = pengirimHttp.send(permintaan, HttpResponse.BodyHandlers.ofString());
            BalasanBayar hasil = pengolahJson.fromJson(balasan.body(), BalasanBayar.class);
            if (hasil != null) {
                return hasil;
            }
        } catch (IOException | InterruptedException ex) {
            System.out.println("Gagal menghubungi server saat proses bayar : " + ex.getMessage());
        }
        return null;
    }

    public List<Transaction> ambilDaftarRiwayat() {
        try {
            HttpRequest permintaan = HttpRequest.newBuilder()
                    .uri(URI.create(ALAMAT_SERVER + "/transaksi"))
                    .timeout(Duration.ofSeconds(10))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> balasan = pengirimHttp.send(permintaan, HttpResponse.BodyHandlers.ofString());
            if (balasan.statusCode() == 200) {
                Type tipeDaftar = new TypeToken<List<Transaction>>() {
                }.getType();
                List<Transaction> hasil = pengolahJson.fromJson(balasan.body(), tipeDaftar);
                return hasil != null ? hasil : new ArrayList<>();
            }
        } catch (IOException | InterruptedException ex) {
            System.out.println("Gagal memuat daftar riwayat transaksi dari server : " + ex.getMessage());
        }
        return new ArrayList<>();
    }

    public boolean tambahRiwayatManual(Transaction catatanBaru) {
        try {
            String isiJson = pengolahJson.toJson(catatanBaru);
            HttpRequest permintaan = HttpRequest.newBuilder()
                    .uri(URI.create(ALAMAT_SERVER + "/transaksi"))
                    .timeout(Duration.ofSeconds(10))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(isiJson))
                    .build();

            HttpResponse<String> balasan = pengirimHttp.send(permintaan, HttpResponse.BodyHandlers.ofString());
            return balasan.statusCode() == 200 || balasan.statusCode() == 201;
        } catch (IOException | InterruptedException ex) {
            System.out.println("Gagal menambah riwayat manual ke server : " + ex.getMessage());
            return false;
        }
    }

    public boolean perbaruiRiwayat(Transaction catatanUbah) {
        try {
            String isiJson = pengolahJson.toJson(catatanUbah);
            HttpRequest permintaan = HttpRequest.newBuilder()
                    .uri(URI.create(ALAMAT_SERVER + "/transaksi/" + catatanUbah.getId()))
                    .timeout(Duration.ofSeconds(10))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(isiJson))
                    .build();

            HttpResponse<String> balasan = pengirimHttp.send(permintaan, HttpResponse.BodyHandlers.ofString());
            return balasan.statusCode() == 200;
        } catch (IOException | InterruptedException ex) {
            System.out.println("Gagal menyimpan perubahan riwayat ke server : " + ex.getMessage());
            return false;
        }
    }

    public boolean hapusRiwayat(int idTransaksi) {
        try {
            HttpRequest permintaan = HttpRequest.newBuilder()
                    .uri(URI.create(ALAMAT_SERVER + "/transaksi/" + idTransaksi))
                    .timeout(Duration.ofSeconds(10))
                    .DELETE()
                    .build();

            HttpResponse<String> balasan = pengirimHttp.send(permintaan, HttpResponse.BodyHandlers.ofString());
            return balasan.statusCode() == 204 || balasan.statusCode() == 200;
        } catch (IOException | InterruptedException ex) {
            System.out.println("Gagal menghapus data riwayat di server : " + ex.getMessage());
            return false;
        }
    }
}
