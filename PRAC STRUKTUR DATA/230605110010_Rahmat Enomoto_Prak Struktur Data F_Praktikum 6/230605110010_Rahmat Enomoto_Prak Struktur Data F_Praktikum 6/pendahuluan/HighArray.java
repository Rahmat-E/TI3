public class HighArray {
    private int[]arr;
    private int nElemen;
    
    public HighArray(int max){
        arr=new int[max];
        nElemen=0;
    }
    
    public void insert(int value) {
        arr[nElemen] = value;
        nElemen++;
        }
    
    public boolean find(int key){
        int i=0;
        for(i=0;i<nElemen;i++){
            if(arr[i]==key){
                break;
            }
        }
        if(i==nElemen){
            return false;
        }else{
            return true;
        }
    }
    
    public boolean delete(int value){
        int i;
        for(i=0;i<nElemen;i++){
            if(value==arr[i]){
                break;
            }
        }
        if(i==nElemen){
            return false;
        }else{
            for(int j=i;j<nElemen;j++){
                arr[j]=arr[j+1];
            }
            nElemen--;
            return true;
        }
        
    }
    
    public void display(){
        for(int i=0;i<nElemen;i++){
            System.out.print(arr[i]+" ");
        }System.out.println("");
    }
    
    public int size(){
        return nElemen;
    }

    public void BubbleSort(){
        int batas,i;
        for(batas=nElemen-1;batas>0;batas--){
            for(i=0;i<batas;i++){
                if(arr[i]>arr[i+1]){
                    swap(i,i+1);
                    }
                }
            }
    }
    
    public void swap(int one,int  two){
        int temp=arr[one];
        arr[one]=arr[two];
        arr[two]=temp;
    }

    public void ShellSort(){
        int in,out;
        int temp;
        int h=nElemen/2;

        while(h>0){
            for(out=h;out<nElemen;out++){
                temp=arr[out];
                in=out;
                while(in>h-1 && arr[in-h]>=temp){
                    arr[in]=arr[in-h];
                    in-=h;
                }
                arr[in]=temp;
                display();
            }
            h/=2;
        }
    }

    public void ShellSort2() {
        int in, out;
        int temp;
        int h = 1;
        while (h <= nElemen / 3) {
            h = 3 * h + 1;
        }
        while (h > 0) {
            for (out = h; out < nElemen; out++) {
                temp = arr[out];
                in = out;
                while (in >= h && arr[in - h] >= temp) {
                    arr[in] = arr[in - h];
                    in -= h;
                }
                arr[in] = temp;
                display(); 
            }
            h = (h - 1) / 3;  
        }
    }
    

    public void QuickSort() {
        recQuickSort(0, nElemen - 1);
    } 
    public void recQuickSort(int batasKiri, int batasKanan) {
        if (batasKanan - batasKiri < 1) { 
            return;
        }
        int pivot = arr[batasKanan]; 
        int partisi = partitionIt(batasKiri, batasKanan, pivot);
        recQuickSort(batasKiri, partisi - 1); 
        recQuickSort(partisi + 1, batasKanan); 
    }
    public int partitionIt(int batasKiri, int batasKanan, int pivot) {
        int indexKiri = batasKiri - 1; 
        int indexKanan = batasKanan; 
    
        while (true) {
            while (indexKiri < batasKanan && arr[++indexKiri] < pivot); 
            while (indexKanan > batasKiri && arr[--indexKanan] > pivot); 
    
            if (indexKiri >= indexKanan) {
                break; 
            } else {
                swap(indexKiri, indexKanan); 
            }
        }
        swap(indexKiri, batasKanan);
        display(); 
        return indexKiri;
    }
    
    
    

}












