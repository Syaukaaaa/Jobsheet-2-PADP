public class MataKuliahMain27 {
    public static void main(String[] args) {
        MataKuliah27 mk1 = new MataKuliah27();
        mk1.kodeMK ="Poltek 21";
        mk1.nama ="Analisis Struktruktur Data ";
        mk1.sks= 4 ;
        mk1.jumlahJam= 10;

        mk1.tampilkanInformasi();
        mk1.ubahsks(3);
        mk1.tambahJam(2);
        mk1.kurangiJam(3);
        mk1.tampilkanInformasi();

       
    }
}