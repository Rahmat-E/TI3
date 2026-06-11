package praktikum;

import java.util.Random;


public class HeapSortApp {
    public static void main(String[] args) {
        int size = 10;
        Heap heap = new Heap(size);
        Random random = new Random();

        for (int i = 0; i < size; i++) {
            int value = random.nextInt(100);
            heap.insertAt(i, value);
        }

        System.out.println("Array sebelum sorting:");
        heap.displayArray();

        heap.heapSort();

        System.out.println("Array setelah sorting:");
        heap.displayArray();
    }
}
