public class MahasiswaMain27 {
    public static void main(String[] args) {
        mahasiswa27 mhs1 = new mahasiswa27();
        mhs1.nama ="Muhammad Ali Farhan";
        mhs1.nim ="24437367";
        mhs1.kelas="SI 2J";
        mhs1.ipk= 3.55;

        mhs1.tampilkanInformasi();
        mhs1.ubahKelas("SI 2K");
        mhs1.updateIpk(3.60);
        mhs1.tampilkanInformasi();

        mahasiswa27 mhs2= new mahasiswa27("Annisa Nabila","21415154", 3.25, "TI 2L");
        mhs2.updateIpk(3.30);
        mhs2.tampilkanInformasi();
    }
}
