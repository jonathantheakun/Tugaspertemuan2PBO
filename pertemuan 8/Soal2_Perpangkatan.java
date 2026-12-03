package P8;

public class Soal2_Perpangkatan {
    public double hitungPangkat(double basis, int pangkat) {
        double hasil = 1;
        for (int i = 0; i < pangkat; i++) {
            hasil *= basis;
        }
        return hasil;
    }
}