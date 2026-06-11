package praktikum;
public class Heap {
    private Node[] heapArray;
    private int maxSize;
    private int currentSize;

    public Heap(int size) {
        maxSize = size;
        currentSize = 0;
        heapArray = new Node[maxSize];
    }

    public void insertAt(int index, int value) {
        heapArray[index] = new Node(value);
        currentSize++;
    }

    public void trickleDown(int index) {
        int largerChild;
        Node top = heapArray[index];
        while (index < currentSize / 2) {
            int leftChild = 2 * index + 1;
            int rightChild = leftChild + 1;
            if (rightChild < currentSize && heapArray[leftChild].getValue() < heapArray[rightChild].getValue()) {
                largerChild = rightChild;
            } else {
                largerChild = leftChild;
            }
            if (top.getValue() >= heapArray[largerChild].getValue()) {
                break;
            }
            heapArray[index] = heapArray[largerChild];
            index = largerChild;
        }
        heapArray[index] = top;
    }

    public void displayArray() {
        for (int i = 0; i < maxSize; i++) {
            if (heapArray[i] != null) {
                System.out.print(heapArray[i].getValue() + " ");
            } else {
                System.out.print("-- ");
            }
        }
        System.out.println();
    }

    public void heapSort() {
        for (int j = (currentSize / 2) - 1; j >= 0; j--) {
            trickleDown(j);
        }
        for (int j = maxSize - 1; j >= 0; j--) {
            Node largestNode = heapArray[0];
            heapArray[0] = heapArray[j];
            heapArray[j] = largestNode;
            currentSize--;
            trickleDown(0);
        }
    }
}
