import java.time.LocalDate;
import java.util.ArrayList;

public class Pasien {
    private String noRekamMedis;
    private String nama;
    private ArrayList<Konsultasi> riwayatKonsultasi; 
    // riwayatKonsultasi bertipe object karena berupa ArrayList<Konsultasi>

    public String getNoRekamMedis(){
        return noRekamMedis; 
        // Getter untuk mengambil noRekamMedis
    }

    public void setNoRekamMedis(String noRekamMedis){
        this.noRekamMedis = noRekamMedis; 
        // Setter untuk mengubah noRekamMedis
    }

    public String getNama(){
        return nama; 
        // Getter untuk mengambil nama pasien
    }

    public void setNama(String nama){
        this.nama = nama; 
        // Setter untuk mengubah nama pasien
    }

    public Pasien(String noRekamMedis, String nama){
        this.noRekamMedis = noRekamMedis;
        this.nama = nama;
        this.riwayatKonsultasi = new ArrayList<Konsultasi>(); 
        // Baris ini membuat object ArrayList kosong untuk menampung riwayat konsultasi
        // Jika dihilangkan maka riwayatKonsultasi bernilai null, sehingga saat dipakai akan menyebabkan error (NullPointerException)
    }

    public String getInfo(){
        String info = "";
        info += "No Rekam Medis\t: "+ this.noRekamMedis + "\n";
        info += "Nama\t\t: "+this.nama+"\n";
        if (!riwayatKonsultasi.isEmpty()) { 
            // Mengecek apakah daftar riwayatKonsultasi kosong atau tidak
            // Jika tidak kosong → tampilkan semua konsultasi pasien
            info+= "Riwayat Konsultasi :\n";

            for(Konsultasi konsultasi : riwayatKonsultasi){
                info += konsultasi.getInfo(); 
                //Memanggil method getInfo() milik Konsultasi untuk menampilkan detail konsultasi
            }
        } else{
            info += "Belum ada riwayat konsultasi : \n";
        }

        info += "\n";

        return info;
    }

    public void tambahKonsultasi(LocalDate tanggal, Pegawai dokter, Pegawai perawat){
        Konsultasi konsultasi = new Konsultasi(); 
        // Constructor default (tanpa parameter) otomatis tersedia meski tidak ditulis
        konsultasi.setTanggal(tanggal); 
        konsultasi.setDokter(dokter); 
        konsultasi.setPerawat(perawat); 
        riwayatKonsultasi.add(konsultasi);
    }
}
