package P7;
import java.util.Scanner;

public class Tugas3 {
    public static int hitungTrikLahir(int bulan, int tanggal) {
        return (bulan * 100) + tanggal;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan Bulan Lahir : ");
        int bulan = input.nextInt();
        System.out.print("Masukkan Tanggal Lahir : ");
        int tanggal = input.nextInt();

        int hasilAkhir = hitungTrikLahir(bulan, tanggal);
        
        System.out.println("Hasil akhir : " + hasilAkhir);
        System.out.println("Bulan :" + bulan + ", Tanggal :" + tanggal);
        
    }
}
