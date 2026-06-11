public class HighArrayApp2 {
        public static void main(String[] args) {
        int maxSize=100;
        HighArray arr=new HighArray(maxSize);
        
        arr.insert(80);
        arr.insert(60);
        arr.insert(53);
        arr.insert(42);
        arr.insert(77);
        arr.insert(11);
        arr.insert(26);
        arr.insert(37);
        System.out.println("====Knuth's interval====");
        arr.ShellSort2();
    }
}




