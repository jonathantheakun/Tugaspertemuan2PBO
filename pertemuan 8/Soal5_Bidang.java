package P8;

public class Soal5_Bidang {
    
    public double hitungLuasHitam(No5BidangPersegi luar, No5BidangPersegi dalam) {
        return luar.hitungLuas() - dalam.hitungLuas();
    }
}

class No5BidangPersegi {
    private double panjang;
    private double lebar;

    public No5BidangPersegi(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    public double hitungLuas() {
        return panjang * lebar;
    }
}