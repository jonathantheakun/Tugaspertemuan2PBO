package P7;

import java.util.Scanner;

class DataMahasiswa {
    String nama,npm,kelas;

    public DataMahasiswa(String nama, String npm, String kelas) {
        this.nama = nama;   
        this.npm = npm;
        this.kelas = kelas;
    }

    public void Tampilkan() {
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class Tugas7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();
        System.out.print("Masukkan NPM: ");
        String npm = input.nextLine();
        System.out.print("Masukkan Kelas: ");
        String kelas = input.nextLine();

        DataMahasiswa mhs = new DataMahasiswa(nama, npm, kelas);
        mhs.Tampilkan();

    }
}
