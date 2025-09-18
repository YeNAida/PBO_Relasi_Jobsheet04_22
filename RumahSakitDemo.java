import java.time.LocalDate;

public class RumahSakitDemo {
    public static void main(String[] args) {
        Pegawai ani = new Pegawai("1234", "dr.Ani"); 
        // Membuat object Pegawai untuk dokter Ani
        Pegawai bagus = new Pegawai("4567", "dr.Bagus"); 
        // Membuat object Pegawai untuk dokter Bagus

        Pegawai desi = new Pegawai("1234", "Ns.Desi"); 
        Pegawai eka = new Pegawai("4567", "Ns.Eka");

        Pasien pasien1 = new Pasien("343298", "Puspa Widya"); 
        // Membuat object Pasien dengan constructor berparameter
        pasien1.tambahKonsultasi(LocalDate.of(2021, 8, 11), ani,desi);
        pasien1.tambahKonsultasi(LocalDate.of(2021, 9, 11), desi, eka);

        System.out.println(pasien1.getInfo());

        Pasien pasien2 = new Pasien("997744", "Yenny Anggraeni");
        System.out.println(pasien2.getInfo());
    }
}
