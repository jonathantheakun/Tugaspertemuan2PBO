package P7;

class Civitas {
    String nama;
}

class Dosen extends Civitas {
    String nidn;

    public Dosen(String nama, String nidn) {
        this.nama = nama;
        this.nidn = nidn;
    }

    public void TampilDosen() {
        System.out.println("Dosen Nama: " + this.nama + ", NIDN: " + this.nidn);
    }
}

class Mahasiswa extends Civitas {
    String npm;

    public Mahasiswa(String nama, String npm) {
        this.nama = nama;
        this.npm = npm;
    }

    public void TampilMhs() {
        System.out.println("Mahasiswa Nama: " + this.nama + ", NPM: " + this.npm);
    }
}

class Staff extends Civitas {
    String nip;

    public Staff(String nama, String nip) {
        this.nama = nama;
        this.nip = nip;
    }

    public void TampilStaff() {
        System.out.println("Staff Nama: " + this.nama + ", NIP: " + this.nip);
    }
}

public class Tugas6 {
    public static void main(String[] args) {
        Dosen d = new Dosen("Denis", "552010");
        Mahasiswa m = new Mahasiswa("Yanto", "552011");
        Staff s = new Staff("Wowo", "552012");

        d.TampilDosen();
        m.TampilMhs();
        s.TampilStaff();
    }
}