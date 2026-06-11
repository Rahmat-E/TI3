package dua;

public class DataArrayApp {
    public static void main(String[] args) {
        int maxsize = 100;
        DataArray arr = new DataArray(maxsize);
        arr.insert(16650270, "Agung", "Madiun");
        arr.insert(16650230, "Sofi", "Semarang");
        arr.insert(16650280, "Arina", "Malang");
        arr.insert(16650260, "Helmi", "Madura");
        arr.insert(16650220, "Ismail", "Banyuwangi");
        arr.insert(16650240, "Dinda", "Bandung");
        arr.insert(16650250, "Rais", "Ambon");
        arr.insert(16650200, "Jundi", "Malang");
        arr.insert(16650210, "Ahmad", "Sidoarjo");

        System.out.println("Data mahasiswa sebelum diurutkan:");
        arr.displayArray();
        System.out.println("1. Sorting Mahasiswa by NIM");
        arr.sortByNim();
        arr.displayArray();
        System.out.println("2. Sorting Mahasiswa by NAME");
        arr.sortByName();
        arr.displayArray();
    }
}
