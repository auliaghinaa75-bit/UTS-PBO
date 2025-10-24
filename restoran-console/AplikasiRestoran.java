import java.util.ArrayList;
import java.util.HashMap;

public class AplikasiRestoran {
    private ArrayList<User> daftarUser = new ArrayList<>();
    private ArrayList<Menu> daftarMenu = new ArrayList<>();
    private ArrayList<Pesanan> daftarPesanan = new ArrayList<>();
    private ArrayList<Pembayaran> daftarPembayaran = new ArrayList<>();
    private ArrayList<Kasir> daftarKasir = new ArrayList<>();
    private User userAktif;

    public void inisialisasiData() {
        Menu m1 = new Menu("M001", "Nasi Goreng", 15000, 10);
        Menu m2 = new Menu("M002", "Ayam Bakar", 20000, 5);
        daftarMenu.add(m1);
        daftarMenu.add(m2);

        User u1 = new User("U001", "Ghinaa", "ghinaa123", "pass123", "customer");
        daftarUser.add(u1);

        Kasir k1 = new Kasir("K001");
        daftarKasir.add(k1);

        System.out.println("Data awal berhasil diinisialisasi.");
    }

    // === LOGIN ===
    public User login(String username, String password) {
        for (User u : daftarUser) {
            if (u.login(username, password)) {
                userAktif = u;
                return u;
            }
        }
        return null;
    }

    public void setUserAktif(User user) {
        this.userAktif = user;
    }

    // === USER ===
    public void tambahUser(String nama, String username, String password) {
        User user = new User("U" + System.currentTimeMillis(), nama, username, password, "customer");
        daftarUser.add(user);
        System.out.println("User berhasil ditambahkan.");
    }

    // === MENU ===
    public void tambahMenu(String id, String nama, double harga, int stok) {
        Menu menu = new Menu(id, nama, harga, stok);
        daftarMenu.add(menu);
        System.out.println("Menu berhasil ditambahkan!");
    }

    public void lihatMenu() {
        System.out.println("=== DAFTAR MENU RESTORAN ===");
        for (Menu m : daftarMenu) {
            m.tampilMenu();
        }
    }

    public Menu cariMenu(String idMenu) {
        for (Menu m : daftarMenu) {
            if (m.getIdMenu().equalsIgnoreCase(idMenu)) {
                return m;
            }
        }
        return null;
    }

    // === PESANAN ===
    public Pesanan buatPesanan(Menu menuDipilih, int jumlah) {
        Pesanan pesanan = new Pesanan("P" + System.currentTimeMillis(), "24 Oktober 2025", userAktif);
        pesanan.tambahMenu(menuDipilih, jumlah);
        daftarPesanan.add(pesanan);
        System.out.println("Pesanan berhasil ditambahkan.");
        pesanan.tampilPesanan();
        return pesanan;
    }

    public void lihatPesanan() {
        System.out.println("=== DATA PESANAN ===");
        for (Pesanan p : daftarPesanan) {
            p.tampilPesanan();
        }
    }

    // === PEMBAYARAN ===
    public Pembayaran prosesPembayaran(Pesanan pesanan, String metode) {
        Pembayaran pembayaran = new Pembayaran(5000 + daftarPembayaran.size(), 1);
        pembayaran.setTotalBayar(pesanan.hitungTotal());
        pembayaran.pilihMetodePembayaran(metode);
        pembayaran.prosesPembayaran();
        pembayaran.cetakStruk();
        pembayaran.konfirmasiPembayaran();
        daftarPembayaran.add(pembayaran);
        return pembayaran;
    }

    // === LAPORAN RINCI ===
    public void tampilLaporan() {
        System.out.println("=== LAPORAN PESANAN LENGKAP ===");
        System.out.println("Tanggal: 24 Oktober 2025");
        System.out.println("Jumlah pesanan: " + daftarPesanan.size());
        double totalPendapatan = 0;
        int no = 1;

        for (Pesanan p : daftarPesanan) {
            System.out.println("\nPesanan #" + no);
            System.out.println("ID: " + p.getIdPesanan());
            System.out.println("Pemesan: " + p.getUser().getNama());
            System.out.println("Tanggal: " + p.getTanggal());

            // Hitung jumlah per menu
            HashMap<String, Integer> jumlahPerMenu = new HashMap<>();
            HashMap<String, Double> hargaPerMenu = new HashMap<>();

            for (Menu m : p.getDaftarMenu()) {
                String nama = m.getNamaMenu();
                jumlahPerMenu.put(nama, jumlahPerMenu.getOrDefault(nama, 0) + 1);
                hargaPerMenu.put(nama, m.getHarga());
            }

            double totalPesanan = 0;
            System.out.println("Detail Menu:");
            for (String namaMenu : jumlahPerMenu.keySet()) {
                int jumlah = jumlahPerMenu.get(namaMenu);
                double harga = hargaPerMenu.get(namaMenu);
                double subtotal = jumlah * harga;
                System.out.println("- " + namaMenu + " x" + jumlah + " = Rp" + subtotal);
                totalPesanan += subtotal;
            }

            System.out.println("Total Pesanan: Rp" + totalPesanan);
            totalPendapatan += totalPesanan;
            no++;
        }

        System.out.println("\n=== TOTAL PENDAPATAN HARI INI ===");
        System.out.println("Rp" + totalPendapatan);
    }

    // === GETTER ===
    public ArrayList<User> getDaftarUser() {
        return daftarUser;
    }

    public ArrayList<Menu> getDaftarMenu() {
        return daftarMenu;
    }

    public ArrayList<Pesanan> getDaftarPesanan() {
        return daftarPesanan;
    }

    public User getUserAktif() {
        return userAktif;
    }
}
