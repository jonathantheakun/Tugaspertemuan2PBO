package P7;
//Class adalah blueprint atau cetak biru (rancangan) 
//yang mendefinisikan atribut (properti/data) dan method (perilaku/fungsi).
//Object adalah instansiasi (perwujudan nyata) dari sebuah kelas.
//·Mekanisme: Proses pembuatan objek dari kelas disebut instansiasi.
//Di Java, ini dilakukan menggunakan kata kunci new yang 
//akan mengalokasikan memori dan memanggil constructor dari kelas tersebut.
class Mobil {
    String merk,warna;

    Mobil(String merk, String warna) {
        this.merk = merk;
        this.warna = warna;
    }

    void Info() {
        System.out.println("mobil " + merk + " berwarna " + warna);
    }
}
public class Tugas1 {
    public static void main(String[] args) {
        Mobil m = new Mobil("Bugati", "Merah"); 
        m.Info();
    }
}