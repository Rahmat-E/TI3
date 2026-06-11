package praktikum;
class Method {

    // Merge Sort untuk pengurutan berdasarkan Nama
    public void mergeSortByName(Mahasiswa[] mahasiswa, int kiri, int kanan) {
        if (kiri < kanan) {
            int tengah = (kiri + kanan) / 2;
            mergeSortByName(mahasiswa, kiri, tengah);
            mergeSortByName(mahasiswa, tengah + 1, kanan);
            merge(mahasiswa, kiri, tengah, kanan);
        }
    }
    private void merge(Mahasiswa[] mahasiswa, int kiri, int tengah, int kanan) {
        int n1 = tengah - kiri + 1;
        int n2 = kanan - tengah;
        Mahasiswa[] leftArray = new Mahasiswa[n1];
        Mahasiswa[] rightArray = new Mahasiswa[n2];
        System.arraycopy(mahasiswa, kiri, leftArray, 0, n1);
        System.arraycopy(mahasiswa, tengah + 1, rightArray, 0, n2);
        int i = 0, j = 0;
        int k = kiri;
        while (i < n1 && j < n2) {
            if (leftArray[i].getNama().compareTo(rightArray[j].getNama()) <= 0) {
                mahasiswa[k] = leftArray[i];
                i++;
            } else {
                mahasiswa[k] = rightArray[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            mahasiswa[k] = leftArray[i];
            i++;
            k++;
        }
        while (j < n2) {
            mahasiswa[k] = rightArray[j];
            j++;
            k++;
        }
    }

    // Shell Sort untuk pengurutan berdasarkan NIM
    public void shellSortByNim(Mahasiswa[] mahasiswa) {
        int n = mahasiswa.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                Mahasiswa temp = mahasiswa[i];
                int j;
                for (j = i; j >= gap && mahasiswa[j - gap].getNim().compareTo(temp.getNim()) > 0; j -= gap) {
                    mahasiswa[j] = mahasiswa[j - gap];
                }
                mahasiswa[j] = temp;
            }
        }
    }

    // Quick Sort untuk pengurutan berdasarkan Nama
    public void quickSortByName(Mahasiswa[] mahasiswa, int low, int high) {
        if (low < high) {
            int pi = partition(mahasiswa, low, high);
            quickSortByName(mahasiswa, low, pi - 1);
            quickSortByName(mahasiswa, pi + 1, high);
        }
    }

    private int partition(Mahasiswa[] mahasiswa, int low, int high) {
        String pivot = mahasiswa[high].getNama();
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            if (mahasiswa[j].getNama().compareTo(pivot) <= 0) {
                i++;
                swap(mahasiswa, i, j);
            }
        }
        swap(mahasiswa, i + 1, high);
        return i + 1;
    }

    private void swap(Mahasiswa[] mahasiswa, int i, int j) {
        Mahasiswa temp = mahasiswa[i];
        mahasiswa[i] = mahasiswa[j];
        mahasiswa[j] = temp;
    }
}
