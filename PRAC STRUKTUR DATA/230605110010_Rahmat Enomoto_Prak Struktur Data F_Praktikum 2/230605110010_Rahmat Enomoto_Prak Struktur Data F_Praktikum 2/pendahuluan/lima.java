public class lima {
    public void selectionSort(int arr[]){
        int nilaiAwal,i,min;
        int nElemen=arr.length;
        for (nilaiAwal = 0; nilaiAwal < nElemen; nilaiAwal++) {
            min=nilaiAwal;
            for (i = nilaiAwal+1; i <nElemen; i++) {
                if(arr[i]<arr[min]){
                    min=i;
                }
            }
            swap(arr,nilaiAwal,min);
        }
    }
    public void swap(int []arr,int one,int two){
        int temp=arr[one];
        arr[one]=arr[two];
        arr[two]=temp;
    }
    public static void main(String[] args) {
        int arr[]={2,3,0,6,5,1};
        lima obj= new lima();
        obj.selectionSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
