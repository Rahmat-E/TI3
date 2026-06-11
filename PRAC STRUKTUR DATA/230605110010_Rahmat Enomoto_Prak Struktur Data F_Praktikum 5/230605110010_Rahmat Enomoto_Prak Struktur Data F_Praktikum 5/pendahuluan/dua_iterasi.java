public class dua_iterasi {

    public int triangleIter(int n) {
        int result = 0;
        for (int i = n; i > 0; i--) {
        result += i;
        }
        return result;
    }

    public int triangleRecur (int n){
        if (n == 1) {
            return 1;
        } else {
            return n + triangleRecur(n - 1);
        }
    }
}
