public class Hitung {
    public static int power(int base, int exp) {
        if (exp == 0) { 
            return 1;
        } else if (exp % 2 == 0) { 
            return power(base * base, exp / 2);
        } else {
            return base * power(base, exp - 1);
        }
    }
    public static void main(String[] args) {
        int result1 = power(2, 10);
        int result2 = power(3, 5);
        int result3 = power(3, 16);
        System.out.println("2^10 = " + result1);
        System.out.println("3^5 = " + result2);
        System.out.println("3^16 = " + result3);
    }
}
