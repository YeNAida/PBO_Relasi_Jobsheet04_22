import java.time.LocalDate;

public class PerpustakaanDemo {
    public static void main(String[] args) {
        // Membuat object Buku
        Buku b1 = new Buku("B001", "Pemrograman Java", "Andi");
        Buku b2 = new Buku("B002", "Basis Data", "Budi");
        Buku b3 = new Buku("B003", "Algoritma", "Citra");

        // Membuat object Pengunjung
        Pengunjung p1 = new Pengunjung("P001", "Yola");
        // Menambahkan riwayat peminjaman untuk p1
        p1.tambahPeminjaman(LocalDate.of(2025, 3, 1), LocalDate.of(2025, 3, 10), b1);
        p1.tambahPeminjaman(LocalDate.of(2025, 3, 5), LocalDate.of(2025, 3, 15), b2);

        Pengunjung p2 = new Pengunjung("P002", "Aida");
        // p2 belum pernah melakukan peminjaman

        // Menampilkan informasi pengunjung beserta riwayat peminjamannya
        System.out.println(p1.getInfo());
        System.out.println(p2.getInfo());
    }
}
