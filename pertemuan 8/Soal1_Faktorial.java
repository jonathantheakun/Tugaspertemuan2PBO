package P8;

public class Soal1_Faktorial {
    public long hitung(int n) {
        long hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }
}