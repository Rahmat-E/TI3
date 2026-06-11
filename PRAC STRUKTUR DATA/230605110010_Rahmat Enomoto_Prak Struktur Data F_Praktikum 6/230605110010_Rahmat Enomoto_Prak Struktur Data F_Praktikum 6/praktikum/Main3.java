package praktikum;

public class Main3 {
    public static void main(String[] args) {
        Mahasiswa[] mahasiswa = {
            new Mahasiswa("230605110013", "agus"),
            new Mahasiswa("230605110094", "herman"),
            new Mahasiswa("230605110034", "bambang"),
            new Mahasiswa("230605110010", "rahmat"),
        };
        Method sortingMethods = new Method();
        // Merge Sort berdasarkan Nama
 
        // Quick Sort berdasarkan Nama
        System.out.println("Sebelum Quick Sort (Nama):");
        display(mahasiswa);
        sortingMethods.quickSortByName(mahasiswa, 0, mahasiswa.length - 1);
        System.out.println("Setelah Quick Sort berdasarkan Nama:");
        display(mahasiswa);
    }
    public static void display(Mahasiswa[] mahasiswa) {
        for (Mahasiswa m : mahasiswa) {
            System.out.println("NIM: " + m.getNim() + ", Nama: " + m.getNama());
        }
        System.out.println();
    }
}

