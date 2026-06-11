public class enam {
    public void selectionSort(int arr[]){
        int nilaiAwal, i, min;
        int nElemen = arr.length;
        for (nilaiAwal = 0; nilaiAwal < nElemen - 1; nilaiAwal++) {
            min = nilaiAwal; 
            for (i = nilaiAwal + 1; i < nElemen; i++) {
                if (arr[i] < arr[min]) {
                    min = i;
                }
            }
            System.out.println("Tukar " + arr[nilaiAwal] + " dengan " + arr[min]);
            swap(arr, nilaiAwal, min);
            System.out.print("hasil setelah di swap: ");
            for (int k = 0; k < arr.length; k++) {
                System.out.print(arr[k] + " ");
            }
            System.out.println(); 
        }
    }
    public void swap(int[] arr, int one, int two) {
        int temp = arr[one];
        arr[one] = arr[two];
        arr[two] = temp;
    }
    public static void main(String[] args) {
        int arr[] = {2, 3, 0, 6, 5, 1};
        enam obj = new enam();
        obj.selectionSort(arr);

        System.out.print("Array yang sudah diurutkan: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
