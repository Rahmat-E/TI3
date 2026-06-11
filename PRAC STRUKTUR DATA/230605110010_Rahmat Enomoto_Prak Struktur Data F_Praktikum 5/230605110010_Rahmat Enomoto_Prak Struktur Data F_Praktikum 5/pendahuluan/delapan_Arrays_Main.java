public class delapan_Arrays_Main {
    public static void main(String[] args) {
        delapan_Arrays arr=new delapan_Arrays(10);

        arr.insert(35);
        arr.insert(10);
        arr.insert(55);
        arr.insert(20);
        arr.insert(50);
        arr.insert(25);
        arr.insert(5);
        arr.insert(60);
        arr.insert(15);
        arr.insert(30);
        arr.display();

        arr.mergeSort();
        arr.display();
    }

    
}
