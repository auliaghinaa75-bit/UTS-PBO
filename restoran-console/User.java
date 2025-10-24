public class User {
    // === ATTRIBUTES ===
    private String idUser;
    private String nama;
    private String username;
    private String password;
    private String role;

    // === CONSTRUCTOR (optional) ===
    public User(String idUser, String nama, String username, String password, String role) {
        this.idUser = idUser;
        this.nama = nama;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // === METHODS ===
    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public void logout() {
        System.out.println(nama + " telah logout.");
    }

    public void lihatMenu(Menu[] daftarMenu) {
        System.out.println("=== Menu Tersedia ===");
        for (Menu m : daftarMenu) {
            m.tampilMenu();
        }
    }

    public void pesanMenu(Menu menu, int jumlah) {
        if (menu.getStok() >= jumlah) {
            menu.updateStok(-jumlah);
            System.out.println(nama + " memesan " + jumlah + " x " + menu.getNamaMenu());
        } else {
            System.out.println("Stok tidak mencukupi untuk menu " + menu.getNamaMenu());
        }
    }

    // === GETTER & SETTER (optional)
    public String getIdUser() {
        return idUser;
    }

    public String getNama() {
        return nama;
    }

    public String getUsername() {
        return username;
    }

    public String getRole() {
        return role;
    }
}
