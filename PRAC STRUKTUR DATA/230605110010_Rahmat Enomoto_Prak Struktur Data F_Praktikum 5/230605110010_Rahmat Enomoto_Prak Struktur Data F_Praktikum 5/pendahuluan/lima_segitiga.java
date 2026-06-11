public class lima_segitiga {
    public int faktorialRekur(int n) {
        if (n == 0 || n == 1) { 
            return 1; 
        } else {
            return n * faktorialRekur(n - 1); 
        }
    }
    public int faktorialIter(int n) {
        int result = 1;
        for (int i = n; i > 0; i--) {
            result *= i; 
        }
        return result;
    }    public static void main(String[] args) {
        lima_segitiga obj = new lima_segitiga();
        System.out.println("Faktorial secara rekursif: " + obj.faktorialRekur(5));
        System.out.println("Faktorial secara iteratif: " + obj.faktorialIter(5));
    }
}
