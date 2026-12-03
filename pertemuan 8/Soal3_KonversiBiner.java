package P8;

public class Soal3_KonversiBiner {
    public String ubahKeBiner(int angka) {
        if (angka == 0) return "0";
        
        StringBuilder biner = new StringBuilder();
        int temp = angka;
        while (temp > 0) {
            biner.insert(0, temp % 2); 
            temp = temp / 2;
        }
        return biner.toString();
    }
}