public class DosenMain27 {
    public static void main(String[] args) {
        Dosen27 ds1 = new Dosen27();
        ds1.nama ="Bapak Pramana Yoga";
        ds1.idDosen ="456789";
        ds1.setStatusAktif(true);
        ds1.tahunGabung= 5;
        ds1.bidangKeahlian="Analisis Struktur Data";

        ds1.tampilkanInformasi();
        ds1.hitungMasaKerja(2);
        ds1.ubahKeahlian("Matematika");
        ds1.tampilkanInformasi();  
    }
}
