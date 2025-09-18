import java.time.LocalDate;

public class Konsultasi {
    private LocalDate tanggal; 
    private Pegawai dokter;   // Baris ini menunjukkan bahwa class Konsultasi memiliki relasi dengan class Pegawai
    private Pegawai perawat;  // Baris ini juga menunjukkan relasi dengan class Pegawai
    

    public LocalDate getTanggal(){
        return tanggal; 
        // Getter mengambil nilai atribut tanggal
    }

    public void setTanggal(LocalDate tanggal){
        this.tanggal = tanggal; 
        // Setter mengubah nilai atribut tanggal
    }

    public Pegawai getPegawai(){
        return dokter; 
        // Getter mengambil object dokter
    }

    public void setDokter(Pegawai dokter){
        this.dokter=dokter; 
        // Setter mengubah object dokter
    }

    public Pegawai getPerawat(){
        return perawat; 
        // Getter mengambil object perawat
    }

    public void setPerawat(Pegawai perawat){
        this.perawat=perawat; 
        // Setter mengubah object perawat
    }

    public String getInfo(){
        String info="";
        info += "\tTanggal: "+ tanggal;
        info += ",Dokter: "+ dokter.getInfo();  // Memanggil getInfo() dari class Pegawai untuk menampilkan informasi dokter
        info += ", Perawat: "+perawat.getInfo(); // Memanggil getInfo() dari class Pegawai untuk menampilkan informasi perawat
        info += "\n";

        return info;
    }

    // Meskipun tidak ditulis, Java otomatis menyediakan constructor default tanpa parameter
}
