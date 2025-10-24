public class Menu {
    // === ATTRIBUTES ===
    private String idMenu;
    private String namaMenu;
    private double harga;
    private int stok;

    // === CONSTRUCTOR (optional) ===
    public Menu(String idMenu, String namaMenu, double harga, int stok) {
        this.idMenu = idMenu;
        this.namaMenu = namaMenu;
        this.harga = harga;
        this.stok = stok;
    }

    // === METHODS ===
    public void tampilMenu() {
        System.out.println("ID: " + idMenu + " | " + namaMenu + " | Harga: Rp" + harga + " | Stok: " + stok);
    }

    public void updateStok(int jumlah) {
        this.stok += jumlah;
        System.out.println("Stok menu \"" + namaMenu + "\" diperbarui menjadi: " + stok);
    }

    // === GETTER & SETTER (optional)
    public String getIdMenu() {
        return idMenu;
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }
}
