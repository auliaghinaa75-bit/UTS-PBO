public class Kasir {
    // === ATTRIBUTE ===
    private String idKasir;

    // === CONSTRUCTOR (optional) ===
    public Kasir(String idKasir) {
        this.idKasir = idKasir;
    }

    // === METHODS ===
    public void verifikasiPembayaran(Pembayaran pembayaran) {
        if ("Lunas".equals(pembayaran.getStatusPembayaran())) {
            System.out.println("Pembayaran sudah diverifikasi oleh kasir " + idKasir);
        } else {
            System.out.println("Pembayaran belum lunas. Tidak bisa diverifikasi.");
        }
    }

    public void buatLaporan() {
        System.out.println("Kasir " + idKasir + " sedang membuat laporan transaksi...");
        // Simulasi laporan, bisa dikembangkan dengan data transaksi
    }

    // === GETTER & SETTER (optional)
    public String getIdKasir() {
        return idKasir;
    }

    public void setIdKasir(String idKasir) {
        this.idKasir = idKasir;
    }
}
