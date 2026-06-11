public class empat {
    public void BubbleSort(int[] arr) {
        int nElemen = arr.length;
        for (int batas = nElemen - 1; batas > 0; batas--) {
            for (int i = 0; i < batas; i++) {
                if (arr[i] < arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }
    }
    
    public static void main(String[] args) {
        int arr[]={2,3,0,6,5,2};
        empat obj=new empat();
        obj.BubbleSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
