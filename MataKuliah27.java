
public class MataKuliah27 {

    String kodeMK;
    String nama;
    int sks;
    int jumlahJam;

    void tampilkanInformasi() {
        System.out.println("Kode Mata Kuliah :" + kodeMK);
        System.out.println("Nama Mata Kuliah:" + nama);
        System.out.println("SKS Mata Kuliah  :" + sks);
        System.out.println("Jumlah Jam Mata Kuliah :" + jumlahJam);
    }

    void ubahsks(int sksBaru) {
        sks = sksBaru;
    }

    void tambahJam(int tambahJam) {
        jumlahJam += tambahJam;
    }

    void kurangiJam(int kurangJam) {
        if (jumlahJam < kurangJam) {
            System.out.println("Pengurangan jam tidak dapat dilakukan");
        } else {
            jumlahJam -= kurangJam;
            System.out.println("Pengurangan berhasil.");
            System.out.println("Sisa jumlah jam sekarang: " + jumlahJam);
        }

    }

}
