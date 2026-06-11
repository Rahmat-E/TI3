package StoringObject;

public class DataArray {
    private  Mahasiswa[]mhs;
    private int nElemen;
    // private int[] arr;

    public DataArray(int max){
        mhs=new Mahasiswa[max];
        // arr=new int [max];
        nElemen=0;
    }

 

    public void insert(long angka){
        mhs[nElemen]=new Mahasiswa(angka);
        nElemen++;
    }

    public boolean delete(long searchAngka){
        int i;
        for(i=0;i<nElemen;i++){
            if(mhs[i].getAngka()==searchAngka){
                break;
            }
        }
        if(i==nElemen){
            return false;
        }else{
            for(int j=i;j<nElemen;j++){
                mhs[j]=mhs[j+1];
            }
            nElemen--;
            return true;
        }
    }

    public void displayArray(){
        for (int i = 0; i < nElemen; i++) {
            mhs[i].displayMhs();
        }
    }

    // 230605110010;
    //bubbleSort & selectionSort

    public void BubbleSort() {
        int batas, i;
        for (batas = nElemen - 1; batas > 0; batas--) {
            for (i = 0; i < batas; i++) {
                if (mhs[i].getAngka() > mhs[i + 1].getAngka()) {
                    swap(i, i + 1);
                }
            }
        }
    }
    private void swap(int one, int two) {
        Mahasiswa temp = mhs[one];
        mhs[one] = mhs[two];
        mhs[two] = temp;
    }

    public void selectionSort() {
        int nilaiAwal, i, min;
        for (nilaiAwal = 0; nilaiAwal < nElemen - 1; nilaiAwal++) {
            min = nilaiAwal;
            for (i = nilaiAwal + 1; i < nElemen; i++) {
                if (mhs[i].getAngka() < mhs[min].getAngka()) {
                    min = i;
                }
            }
            swap(nilaiAwal, min);
        }
    }
}

