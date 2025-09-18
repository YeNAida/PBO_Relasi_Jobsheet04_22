public class Pegawai {
    private String nip;
    private String nama;
    
    public Pegawai (String nip, String nama){
        this.nip = nip;
        this.nama = nama;
    }
     
    public String getNip(){
        return nip; 
        // Getter digunakan untuk mengambil nilai atribut nip
    }

    public void setNip(String nip){
        this.nip = nip; 
        // Setter digunakan untuk mengubah nilai atribut nip
    }

    public String getNama(){
        return nama; 
        // Getter digunakan untuk mengambil nilai atribut nama
    }

    public void setNama(String nama){
        this.nama = nama; 
        // Setter digunakan untuk mengubah nilai atribut nama
    }

    public String getInfo(){
        return nama+"("+nip+")";
    }
}


