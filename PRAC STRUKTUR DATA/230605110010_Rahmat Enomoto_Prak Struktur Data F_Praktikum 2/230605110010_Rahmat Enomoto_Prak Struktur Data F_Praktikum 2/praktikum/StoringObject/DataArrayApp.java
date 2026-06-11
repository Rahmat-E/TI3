package StoringObject;

public class DataArrayApp {
    public static void main(String[] args) {
        int maxsize=100;
        DataArray arr;
        arr=new DataArray(maxsize);
        arr.insert(2);
        arr.insert(245);
        arr.insert(62);
        arr.insert(1324354);
        arr.insert(534);
        arr.insert(8);
        arr.insert(4);
        arr.insert(90);
        System.out.println("bubble sort");
        arr.BubbleSort();
        arr.displayArray();
        System.out.println();
        System.out.println("selection sort");
        arr.selectionSort();
        arr.displayArray();

    }
}
