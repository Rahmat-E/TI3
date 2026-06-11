public class HighArrayApp {
        public static void main(String[] args) {
        int maxSize=100;
        HighArray arr=new HighArray(maxSize);
        
        arr.insert(2);
        arr.insert(3);
        arr.insert(0);
        arr.insert(6);
        arr.insert(5);
        arr.insert(1);
        System.out.print("data awal ");
        arr.display();
        System.out.println();
        arr.BubbleSort();
        System.out.print("hasil: ")
        ;arr.display();
    }
}


