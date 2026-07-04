import java.sql.*;
import java.util.Scanner;

public class LibraryApp {
    static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    static final String DB_URL = "jdbc:mysql://localhost:3306/perpustakaan";
    static final String USER = "root";
    static final String PASS = "";

    private static Connection conn;
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            Class.forName(JDBC_DRIVER);
            conn = DriverManager.getConnection(DB_URL, USER, PASS);

            int pilihan;
            do {
                System.out.println("\n=== MENU PERPUSTAKAAN ===");
                System.out.println("1. Tampil Semua Buku");
                System.out.println("2. Tambah Buku");
                System.out.println("3. Cari Buku");
                System.out.println("4. Ubah Buku");
                System.out.println("5. Hapus Buku");
                System.out.println("0. Keluar");
                System.out.print("Pilihan : ");
                pilihan = sc.nextInt();
                sc.nextLine();

                switch (pilihan) {
                    case 1: tampilData(); break;
                    case 2: tambahData(); break;
                    case 3: cariData(); break;
                    case 4: ubahData(); break;
                    case 5: hapusData(); break;
                }
            } while (pilihan != 0);

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 1. Tampil semua data (pakai view v_buku)
    private static void tampilData() throws SQLException {
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM v_buku");
        System.out.println("\nDAFTAR BUKU PERPUSTAKAAN");
        System.out.println("#   Kode   Judul   Penulis   Penerbit   Tahun   Stok   Status");
        int i = 0;
        while (rs.next()) {
            i++;
            System.out.printf("%d   %s   %s   %s   %s   %d   %d   %s\n",
                i,
                rs.getString("kode_buku"),
                rs.getString("judul_buku"),
                rs.getString("penulis"),
                rs.getString("penerbit"),
                rs.getInt("tahun_terbit"),
                rs.getInt("stok"),
                rs.getString("status")
            );
        }
    }

    // 2. Tambah data
    private static void tambahData() throws SQLException {
        System.out.print("Kode Buku: ");
        String kode = sc.nextLine();
        System.out.print("Judul Buku: ");
        String judul = sc.nextLine();
        System.out.print("Penulis: ");
        String penulis = sc.nextLine();
        System.out.print("Penerbit: ");
        String penerbit = sc.nextLine();
        System.out.print("Tahun Terbit: ");
        int tahun = sc.nextInt();
        System.out.print("Stok: ");
        int stok = sc.nextInt();
        sc.nextLine();

        PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO tbl_buku (kode_buku, judul_buku, penulis, penerbit, tahun_terbit, stok) VALUES (?, ?, ?, ?, ?, ?)");
        ps.setString(1, kode);
        ps.setString(2, judul);
        ps.setString(3, penulis);
        ps.setString(4, penerbit);
        ps.setInt(5, tahun);
        ps.setInt(6, stok);
        ps.executeUpdate();
        System.out.println("Buku berhasil ditambahkan.");
    }

    // 3. Cari data
    private static void cariData() throws SQLException {
        System.out.print("Masukkan kode buku: ");
        String kode = sc.nextLine();
        PreparedStatement ps = conn.prepareStatement(
            "SELECT * FROM tbl_buku WHERE kode_buku=?");
        ps.setString(1, kode);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            System.out.println("Kode Buku: " + rs.getString("kode_buku"));
            System.out.println("Judul Buku: " + rs.getString("judul_buku"));
            System.out.println("Penulis: " + rs.getString("penulis"));
            System.out.println("Penerbit: " + rs.getString("penerbit"));
            System.out.println("Tahun Terbit: " + rs.getInt("tahun_terbit"));
            System.out.println("Stok: " + rs.getInt("stok"));
        } else {
            System.out.println("Data tidak ditemukan.");
        }
    }

    // 4. Ubah data
    private static void ubahData() throws SQLException {
        System.out.print("Masukkan kode buku yang akan diubah: ");
        String kode = sc.nextLine();
        System.out.print("Judul baru: ");
        String judul = sc.nextLine();
        System.out.print("Penulis baru: ");
        String penulis = sc.nextLine();
        System.out.print("Penerbit baru: ");
        String penerbit = sc.nextLine();
        System.out.print("Tahun baru: ");
        int tahun = sc.nextInt();
        System.out.print("Stok baru: ");
        int stok = sc.nextInt();
        sc.nextLine();

        PreparedStatement ps = conn.prepareStatement(
            "UPDATE tbl_buku SET judul_buku=?, penulis=?, penerbit=?, tahun_terbit=?, stok=? WHERE kode_buku=?");
        ps.setString(1, judul);
        ps.setString(2, penulis);
        ps.setString(3, penerbit);
        ps.setInt(4, tahun);
        ps.setInt(5, stok);
        ps.setString(6, kode);
        int rows = ps.executeUpdate();
        if (rows > 0) System.out.println("Data berhasil diubah.");
        else System.out.println("Data tidak ditemukan.");
    }

    // 5. Hapus data
    private static void hapusData() throws SQLException {
        System.out.print("Masukkan kode buku yang akan dihapus: ");
        String kode = sc.nextLine();
        PreparedStatement ps = conn.prepareStatement(
            "DELETE FROM tbl_buku WHERE kode_buku=?");
        ps.setString(1, kode);
        int rows = ps.executeUpdate();
        if (rows > 0) System.out.println("Data berhasil dihapus.");
        else System.out.println("Data tidak ditemukan.");
    }
}
