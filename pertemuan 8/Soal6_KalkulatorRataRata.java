package P8;

public class Soal6_KalkulatorRataRata {
    private int[] nilai;

    public Soal6_KalkulatorRataRata(int... nilai) {
        this.nilai = nilai;
    }

    public HasilRataRata hitungRataRata() {
        int total = 0;
        for (int n : nilai) {
            total += n;
        }
        double rataRata = (double) total / nilai.length;
        return new HasilRataRata(rataRata); 
    }
}

class HasilRataRata {
    private double nilaiRataRata;

    public HasilRataRata(double nilaiRataRata) {
        this.nilaiRataRata = nilaiRataRata;
    }

    public double getNilaiRataRata() {
        return nilaiRataRata;
    }
}