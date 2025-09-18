import java.time.LocalDate;
import java.util.ArrayList;

public class Pengunjung {
    private String idPengunjung;
    private String nama;
    private ArrayList<Peminjaman> riwayatPeminjaman; 
    // Relasi: Pengunjung punya daftar Peminjaman

    public Pengunjung(String idPengunjung, String nama) {
        this.idPengunjung = idPengunjung;
        this.nama = nama;
        this.riwayatPeminjaman = new ArrayList<Peminjaman>(); 
        // Inisialisasi ArrayList agar tidak null saat menambahkan peminjaman
    }

    public String getIdPengunjung() {
        return idPengunjung; // Getter ID Pengunjung
    }

    public void setIdPengunjung(String idPengunjung) {
        this.idPengunjung = idPengunjung; // Setter ID Pengunjung
    }

    public String getNama() {
        return nama; // Getter nama pengunjung
    }

    public void setNama(String nama) {
        this.nama = nama; // Setter nama pengunjung
    }

    public String getInfo() {
        String info = "";
        info += "ID Pengunjung : " + this.idPengunjung + "\n";
        info += "Nama          : " + this.nama + "\n";
        if (!riwayatPeminjaman.isEmpty()) { 
            // Mengecek apakah riwayat peminjaman kosong atau tidak
            info += "Riwayat Peminjaman :\n";
            for (Peminjaman peminjaman : riwayatPeminjaman) {
                info += peminjaman.getInfo(); 
                // Memanggil getInfo() dari Peminjaman untuk menampilkan detail
            }
        } else {
            info += "Belum ada riwayat peminjaman.\n";
        }
        return info;
    }

    public void tambahPeminjaman(LocalDate tPinjam, LocalDate tKembali, Buku buku) {
        Peminjaman peminjaman = new Peminjaman(); // Membuat object Peminjaman baru
        peminjaman.setTanggalPinjam(tPinjam);     // Mengisi tanggal pinjam
        peminjaman.setTanggalKembali(tKembali);   // Mengisi tanggal kembali
        peminjaman.setBuku(buku);                 // Menambahkan Buku yang dipinjam
        peminjaman.setPengunjung(this);           // Relasi ke Pengunjung saat ini
        riwayatPeminjaman.add(peminjaman);        // Menambahkan ke riwayat peminjaman
    }
}
