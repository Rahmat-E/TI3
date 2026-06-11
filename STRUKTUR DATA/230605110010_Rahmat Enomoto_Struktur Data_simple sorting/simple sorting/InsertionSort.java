public class InsertionSort {
    public static void insertionSort(int[] arr) {
        int nElemen = arr.length;
        int i,curIn;
        for (curIn = 1; curIn < nElemen; curIn++) {
            int temp = arr[curIn];
            i = curIn-1;
            while (i >= 0 && arr[i] > temp) {
                arr[i+1] = arr[i];
                i--;
            }
            arr[i + 1] = temp;
        }
    }
    public static void main(String[] args) {
        // nim: 230605110010
        int[] arr = {2, 3, 0, 6, 5, 1};
        insertionSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
