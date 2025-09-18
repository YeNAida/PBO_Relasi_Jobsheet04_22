public class Buku {
    private String kodeBuku;
    private String judul;
    private String pengarang;

    public Buku(String kodeBuku, String judul, String pengarang) {
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.pengarang = pengarang;
        // Constructor dengan parameter untuk memberi nilai awal atribut buku
    }

    public String getKodeBuku() {
        return kodeBuku; // Getter untuk mengambil kode buku
    }

    public void setKodeBuku(String kodeBuku) {
        this.kodeBuku = kodeBuku; // Setter untuk mengubah kode buku
    }

    public String getJudul() {
        return judul; // Getter untuk mengambil judul buku
    }

    public void setJudul(String judul) {
        this.judul = judul; // Setter untuk mengubah judul buku
    }

    public String getPengarang() {
        return pengarang; // Getter untuk mengambil nama pengarang
    }

    public void setPengarang(String pengarang) {
        this.pengarang = pengarang; // Setter untuk mengubah nama pengarang
    }

    public String getInfo() {
        return judul + " oleh " + pengarang + " (Kode: " + kodeBuku + ")";
        // Mengembalikan informasi lengkap tentang buku
    }
}
