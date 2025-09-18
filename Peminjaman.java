import java.time.LocalDate;

public class Peminjaman {
    private LocalDate tanggalPinjam;   // Atribut untuk menyimpan tanggal peminjaman
    private LocalDate tanggalKembali;  // Atribut untuk menyimpan tanggal pengembalian
    private Buku buku;                 // Relasi: Peminjaman berhubungan dengan Buku
    private Pengunjung pengunjung;     // Relasi: Peminjaman berhubungan dengan Pengunjung

    public LocalDate getTanggalPinjam() {
        return tanggalPinjam; // Getter tanggal pinjam
    }

    public void setTanggalPinjam(LocalDate tanggalPinjam) {
        this.tanggalPinjam = tanggalPinjam; // Setter tanggal pinjam
    }

    public LocalDate getTanggalKembali() {
        return tanggalKembali; // Getter tanggal kembali
    }

    public void setTanggalKembali(LocalDate tanggalKembali) {
        this.tanggalKembali = tanggalKembali; // Setter tanggal kembali
    }

    public Buku getBuku() {
        return buku; // Getter untuk mengambil object Buku
    }

    public void setBuku(Buku buku) {
        this.buku = buku; // Setter untuk mengisi object Buku
    }

    public Pengunjung getPengunjung() {
        return pengunjung; // Getter untuk mengambil object Pengunjung
    }

    public void setPengunjung(Pengunjung pengunjung) {
        this.pengunjung = pengunjung; // Setter untuk mengisi object Pengunjung
    }

    public String getInfo() {
        String info = "";
        info += "\tTanggal Pinjam: " + tanggalPinjam;
        info += ", Tanggal Kembali: " + tanggalKembali;
        info += ", Buku: " + buku.getInfo(); // Memanggil getInfo() dari class Buku
        info += "\n";
        return info;
    }
}
