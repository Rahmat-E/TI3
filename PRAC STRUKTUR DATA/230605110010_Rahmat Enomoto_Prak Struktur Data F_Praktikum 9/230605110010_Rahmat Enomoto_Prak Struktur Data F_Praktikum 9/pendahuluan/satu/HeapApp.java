public class HeapApp{
    public static void main(String[] args) {
        Heap hp=new Heap(35);

        hp.insert(10);
        hp.insert(20);
        hp.insert(30);
        hp.insert(40);
        hp.insert(50);
        hp.insert(60);
        hp.insert(70);
        hp.insert(80);
        hp.insert(81);
        hp.insert(82);
        hp.insert(83);
        hp.insert(84);
        hp.insert(85);
        hp.displayHeap();

        hp.insert(90);
        hp.insert(91);
        hp.insert(92);
        System.out.println("nomer3");
        hp.displayHeap();

        // hp.remove();
        // System.out.println("nomer4");
        // hp.displayHeap();
        
        // hp.change(2, 85);
        // System.out.println("nomer5");
        // hp.displayHeap();
    }
}