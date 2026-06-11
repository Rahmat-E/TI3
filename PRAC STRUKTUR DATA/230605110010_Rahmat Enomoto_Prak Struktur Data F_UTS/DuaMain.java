public class DuaMain {
    public static void main(String[] args) {
        Dua fibonacciDua=new Dua();
        System.out.println("fibonacci:");
        for (int i = 1; i <= 10; i++) {
            System.out.print(fibonacciDua.fibonacci(i) + ", ");
        }System.out.println();
    }
}
