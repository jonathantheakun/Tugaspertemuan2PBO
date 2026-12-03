package P8;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("========== SOAL 1: FAKTORIAL ==========");
        Soal1_Faktorial faktorial = new Soal1_Faktorial();
        System.out.println("Faktorial dari 5 adalah: " + faktorial.hitung(5));

        System.out.println("\n========== SOAL 2: PERPANGKATAN ==========");
        Soal2_Perpangkatan pangkat = new Soal2_Perpangkatan();
        System.out.println("2 pangkat 3 adalah: " + pangkat.hitungPangkat(2, 3));

        System.out.println("\n========== SOAL 3: BILANGAN BINER ==========");
        Soal3_KonversiBiner biner = new Soal3_KonversiBiner();
        System.out.println("Biner dari 10 adalah: " + biner.ubahKeBiner(10));
        System.out.println("Biner dari 25 adalah: " + biner.ubahKeBiner(25));

        System.out.println("\n========== SOAL 4: PROGRAM KASIR ==========");
        Soal4_Kasir kasir1 = new Soal4_Kasir(50000);
        System.out.println("Total (Hanya Harga): Rp " + kasir1.hitungTotal());
        Soal4_Kasir kasir2 = new Soal4_Kasir(50000, 3);
        System.out.println("Total (Harga & Jumlah): Rp " + kasir2.hitungTotal());
        Soal4_Kasir kasir3 = new Soal4_Kasir(50000, 3, 15000);
        System.out.println("Total (Lengkap): Rp " + kasir3.hitungTotal());

        System.out.println("\n========== SOAL 5: LUAS BIDANG HITAM ==========");
        No5BidangPersegi persegiLuar = new No5BidangPersegi(17, 14); 
        No5BidangPersegi persegiDalam = new No5BidangPersegi(8, 10); 
        
        Soal5_Bidang hitungLuas = new Soal5_Bidang();
        double luasHitam = hitungLuas.hitungLuasHitam(persegiLuar, persegiDalam);
        System.out.println("Luas bidang hitam: " + luasHitam + " satuan luas");

        System.out.println("\n========== SOAL 6: RATA-RATA ==========");
        Soal6_KalkulatorRataRata kalkulator = new Soal6_KalkulatorRataRata(80, 90, 75, 85, 95);
        HasilRataRata hasil = kalkulator.hitungRataRata();
        System.out.println("Rata-rata nilai: " + hasil.getNilaiRataRata());

        System.out.println("\n========== SOAL 7: PASS BY REFERENCE ==========");
        int[] deretAngka = new int[5]; 
        Soal7_PassByReference pembuat = new Soal7_PassByReference();
        
        pembuat.buatBarisan(deretAngka);
        pembuat.tampilkanBarisan(deretAngka);
    }
}