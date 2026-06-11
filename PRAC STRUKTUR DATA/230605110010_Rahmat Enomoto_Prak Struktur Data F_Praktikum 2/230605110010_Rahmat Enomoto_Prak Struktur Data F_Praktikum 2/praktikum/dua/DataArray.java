package dua;

public class DataArray {
    private Mahasiswa[] mhs;
    private int nElemen;
    public DataArray(int max) {
        mhs = new Mahasiswa[max];
        nElemen = 0;
    }
    public void insert(long nim, String nama, String asal) {
        mhs[nElemen] = new Mahasiswa(nim, nama, asal);
        nElemen++;
    }
    public void displayArray() {
        for (int i = 0; i < nElemen; i++) {
            mhs[i].displayMhs();
        }
        System.out.println();
    }
    public void sortByNim() {
        for (int i = 1; i < nElemen; i++) {
            Mahasiswa temp = mhs[i];
            int j = i;
            while (j > 0 && mhs[j - 1].getNim() > temp.getNim()) {
                mhs[j] = mhs[j - 1];
                j--;
            }
            mhs[j] = temp;
        }
    }
    public void sortByName() {
        for (int i = 1; i < nElemen; i++) {
            Mahasiswa temp = mhs[i];
            int j = i;
            while (j > 0 && mhs[j - 1].getNama().compareTo(temp.getNama()) > 0) {
                mhs[j] = mhs[j - 1];
                j--;
            }
            mhs[j] = temp;
        }
    }
}
