import java.util.ArrayList;
import java.util.List;

public class Restoran {
    // === ATTRIBUTES ===
    private int idRestoran;
    private String namaRestoran;
    private String alamat;
    private String noTelepon;
    private List<Menu> daftarMenu = new ArrayList<>();
    private List<Pesanan> daftarPesanan = new ArrayList<>();
    private Kasir kasirAktif;

    // === CONSTRUCTOR ===
    public Restoran(int idRestoran, String namaRestoran, String alamat, String noTelepon) {
        this.idRestoran = idRestoran;
        this.namaRestoran = namaRestoran;
        this.alamat = alamat;
        this.noTelepon = noTelepon;
    }

    // === METHODS ===
    public void tambahMenu(Menu menu) {
        daftarMenu.add(menu);
        System.out.println("Menu \"" + menu.getNamaMenu() + "\" ditambahkan.");
    }

    public void hapusMenu(String idMenu) {
        daftarMenu.removeIf(menu -> menu.getIdMenu().equals(idMenu));
        System.out.println("Menu dengan ID " + idMenu + " dihapus.");
    }

    public void lihatMenu() {
        System.out.println("=== DAFTAR MENU RESTORAN ===");
        for (Menu m : daftarMenu) {
            m.tampilMenu();
        }
    }

    public void buatPesanan(Pesanan pesanan) {
        daftarPesanan.add(pesanan);
        System.out.println("Pesanan baru ditambahkan.");
    }

    public void lihatDaftarPesanan() {
        System.out.println("=== DAFTAR PESANAN ===");
        for (Pesanan p : daftarPesanan) {
            p.tampilPesanan();
        }
    }

    public Menu cariMenu(String idMenu) {
        for (Menu m : daftarMenu) {
            if (m.getIdMenu().equalsIgnoreCase(idMenu)) {
                return m;
            }
        }
        System.out.println("Menu dengan ID \"" + idMenu + "\" tidak ditemukan.");
        return null;
    }

    public void kelolaKasir(Kasir kasir) {
        this.kasirAktif = kasir;
        System.out.println("Kasir aktif diatur ke: " + kasir.getIdKasir());
    }

    public double hitungTotalPendapatan() {
        double total = 0;
        for (Pesanan p : daftarPesanan) {
            total += p.hitungTotal();
        }
        return total;
    }

    // === GETTER & SETTER ===
    public int getIdRestoran() {
        return idRestoran;
    }

    public String getNamaRestoran() {
        return namaRestoran;
    }

    public String getAlamat() {
        return alamat;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public Kasir getKasirAktif() {
        return kasirAktif;
    }

    public List<Menu> getDaftarMenu() {
        return daftarMenu;
    }

    public List<Pesanan> getDaftarPesanan() {
        return daftarPesanan;
    }
}
