
public class Dosen27 {

    String idDosen;
    String nama;
    boolean statusAktif;
    int tahunGabung;
    String bidangKeahlian;

    void tampilkanInformasi() {
        System.out.println("Id Dosen:" + idDosen);
        System.out.println("Nama Dosen :" + nama);
        System.out.println("Tahun Bergabung:" + tahunGabung);
        System.out.println("Bidang Keahlian :" + bidangKeahlian);
    }

    void setStatusAktif(boolean status){
    if (status == true) {
        System.out.println("Dosen AKTIF.");
    } else {
        System.out.println("Dosen TIDAK AKTIF.");
    }

    }
    void hitungMasaKerja(int tahun){
        tahunGabung -= tahun;
    }
        
        
    void ubahKeahlian(String bidang){
        bidangKeahlian=bidang;
    }
}
 
