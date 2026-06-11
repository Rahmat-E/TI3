package praktikum;

public class Main2 {
    public static void main(String[] args) {
        Mahasiswa[] mahasiswa = {
            new Mahasiswa("230605110013", "agus"),
            new Mahasiswa("230605110094", "herman"),
            new Mahasiswa("230605110034", "bambang"),
            new Mahasiswa("230605110010", "rahmat"),
        };
        Method sortingMethods = new Method();

        // Shell Sort berdasarkan NIM
        System.out.println("Sebelum Shell Sort (NIM):");
        display(mahasiswa);
        sortingMethods.shellSortByNim(mahasiswa);
        System.out.println("Setelah Shell Sort berdasarkan NIM:");
        display(mahasiswa);
    }

    public static void display(Mahasiswa[] mahasiswa) {
        for (Mahasiswa m : mahasiswa) {
            System.out.println("NIM: " + m.getNim() + ", Nama: " + m.getNama());
        }
        System.out.println();
    }
}

