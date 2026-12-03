package P8;

public class Soal7_PassByReference {
   
    public void buatBarisan(int[] arr) {
        int nilaiAwal = 6;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = nilaiAwal;
            nilaiAwal *= 2;
        }
    }

    public void tampilkanBarisan(int[] arr) {
        System.out.print("{");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
        System.out.println("}");
    }
}