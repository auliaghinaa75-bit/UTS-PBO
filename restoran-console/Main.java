import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AplikasiRestoran app = new AplikasiRestoran();
        app.inisialisasiData();

        while (true) {
            System.out.println("\n=== SISTEM RESTORAN TUBATU GARDEN ===");
            System.out.println("1. Login");
            System.out.println("2. Tambah User");
            System.out.println("3. Tambah Menu");
            System.out.println("4. Lihat Menu");
            System.out.println("5. Buat Pesanan");
            System.out.println("6. Lihat Pesanan");
            System.out.println("7. Laporan Rinci");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Input harus angka. Coba lagi.");
                scanner.nextLine();
                continue;
            }

            int pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Username: ");
                    String username = scanner.nextLine();
                    System.out.print("Password: ");
                    String password = scanner.nextLine();
                    User user = app.login(username, password);
                    if (user != null) {
                        System.out.println("Login berhasil sebagai " + user.getNama());
                        app.setUserAktif(user);
                    } else {
                        System.out.println("Login gagal. Username atau password salah.");
                    }
                    break;

                case 2:
                    System.out.print("Nama: ");
                    String nama = scanner.nextLine();
                    System.out.print("Username: ");
                    String usern = scanner.nextLine();
                    System.out.print("Password: ");
                    String pass = scanner.nextLine();
                    app.tambahUser(nama, usern, pass);
                    break;

                case 3:
                    System.out.print("ID Menu: ");
                    String id = scanner.nextLine();
                    System.out.print("Nama Menu: ");
                    String namaMenu = scanner.nextLine();
                    System.out.print("Harga: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Harga harus angka. Menu gagal ditambahkan.");
                        scanner.nextLine();
                        break;
                    }
                    double harga = scanner.nextDouble();
                    System.out.print("Stok: ");
                    if (!scanner.hasNextInt()) {
                        System.out.println("Stok harus angka. Menu gagal ditambahkan.");
                        scanner.nextLine();
                        break;
                    }
                    int stok = scanner.nextInt();
                    scanner.nextLine();
                    app.tambahMenu(id, namaMenu, harga, stok);
                    break;

                case 4:
                    app.lihatMenu();
                    break;

                case 5:
                    if (app.getUserAktif() == null) {
                        System.out.println("Silakan login terlebih dahulu.");
                        break;
                    }
                    System.out.print("ID Menu: ");
                    String idMenu = scanner.nextLine();
                    Menu menu = app.cariMenu(idMenu);
                    if (menu != null) {
                        System.out.print("Jumlah: ");
                        if (!scanner.hasNextInt()) {
                            System.out.println("Jumlah harus angka.");
                            scanner.nextLine();
                            break;
                        }
                        int jumlah = scanner.nextInt();
                        scanner.nextLine();
                        Pesanan pesanan = app.buatPesanan(menu, jumlah);
                        app.prosesPembayaran(pesanan, "Cash");
                    } else {
                        System.out.println("Menu tidak ditemukan.");
                    }
                    break;

                case 6:
                    app.lihatPesanan();
                    break;

                case 7:
                    app.tampilLaporan();
                    break;

                case 0:
                    if (app.getUserAktif() != null) {
                        System.out.println("Logout dari akun " + app.getUserAktif().getNama());
                    }
                    System.out.println("Terima kasih telah menggunakan sistem restoran.");
                    return;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }
}
