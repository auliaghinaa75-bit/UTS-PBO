import java.util.Date;

public class Pembayaran {
    // === ATTRIBUTES ===
    private int idPembayaran;
    private Date tanggalPembayaran;
    private double totalBayar;
    private String metodePembayaran;
    private String statusPembayaran;
    private int idPesanan;

    // === CONSTRUCTOR (optional) ===
    public Pembayaran(int idPembayaran, int idPesanan) {
        this.idPembayaran = idPembayaran;
        this.idPesanan = idPesanan;
        this.tanggalPembayaran = new Date(); // default ke tanggal sekarang
        this.statusPembayaran = "Belum Dibayar";
    }

    // === METHODS ===
    public double hitungTotalBayar() {
        return totalBayar;
    }

    public void pilihMetodePembayaran(String metode) {
        this.metodePembayaran = metode;
        System.out.println("Metode pembayaran dipilih: " + metode);
    }

    public boolean prosesPembayaran() {
        if (totalBayar > 0 && metodePembayaran != null) {
            statusPembayaran = "Lunas";
            System.out.println("Pembayaran berhasil diproses.");
            return true;
        } else {
            System.out.println("Pembayaran gagal. Pastikan metode dan total sudah diisi.");
            return false;
        }
    }

    public void cetakStruk() {
        System.out.println("=== STRUK PEMBAYARAN ===");
        System.out.println("ID Pembayaran: " + idPembayaran);
        System.out.println("Tanggal: " + tanggalPembayaran);
        System.out.println("ID Pesanan: " + idPesanan);
        System.out.println("Metode: " + metodePembayaran);
        System.out.println("Total Bayar: Rp" + totalBayar);
        System.out.println("Status: " + statusPembayaran);
    }

    public void konfirmasiPembayaran() {
        if ("Lunas".equals(statusPembayaran)) {
            System.out.println("Pembayaran telah dikonfirmasi.");
        } else {
            System.out.println("Pembayaran belum lunas.");
        }
    }

    public void batalkanPembayaran() {
        statusPembayaran = "Dibatalkan";
        System.out.println("Pembayaran telah dibatalkan.");
    }

    // === SETTER untuk totalBayar (karena tidak dihitung otomatis dari pesanan)
    public void setTotalBayar(double totalBayar) {
        this.totalBayar = totalBayar;
    }

    // === GETTER (optional)
    public String getStatusPembayaran() {
        return statusPembayaran;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }
}
