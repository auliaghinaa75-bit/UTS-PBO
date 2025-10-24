import java.util.ArrayList;

public class Pesanan {
    // === ATTRIBUTES ===
    private String idPesanan;
    private String tanggal;
    private double totalHarga;
    private ArrayList<Menu> daftarMenu = new ArrayList<>();
    private User user;

    // === CONSTRUCTOR ===
    public Pesanan(String idPesanan, String tanggal, User user) {
        this.idPesanan = idPesanan;
        this.tanggal = tanggal;
        this.user = user;
    }

    // === METHODS ===
    public void tambahMenu(Menu menu, int jumlah) {
        for (int i = 0; i < jumlah; i++) {
            daftarMenu.add(menu);
        }
        System.out.println(jumlah + " x " + menu.getNamaMenu() + " ditambahkan ke pesanan.");
    }

    public double hitungTotal() {
        totalHarga = 0;
        for (Menu m : daftarMenu) {
            totalHarga += m.getHarga();
        }
        return totalHarga;
    }

    public void tampilPesanan() {
        System.out.println("=== Detail Pesanan ===");
        System.out.println("ID Pesanan: " + idPesanan);
        System.out.println("Tanggal: " + tanggal);
        System.out.println("User: " + (user != null ? user.getNama() : "Tidak ada"));
        System.out.println("Daftar Menu:");
        for (Menu m : daftarMenu) {
            System.out.println("- " + m.getNamaMenu() + " : Rp" + m.getHarga());
        }
        System.out.println("Total Harga: Rp" + hitungTotal());
    }

    // === GETTER & SETTER ===
    public String getIdPesanan() {
        return idPesanan;
    }

    public void setIdPesanan(String idPesanan) {
        this.idPesanan = idPesanan;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public ArrayList<Menu> getDaftarMenu() {
        return daftarMenu;
    }
}
