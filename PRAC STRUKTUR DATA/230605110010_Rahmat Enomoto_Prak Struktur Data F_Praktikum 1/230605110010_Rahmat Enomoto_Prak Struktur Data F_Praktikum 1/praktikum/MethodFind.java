public class MethodFind { 
    public int Find(int[] arr, int key) {
        int batasBAwah = 0;
        int batasAtas = arr.length - 1;
        while (batasBAwah <= batasAtas) {
            int curIn = (batasAtas + batasBAwah) / 2;

        //untuk kemungkinan jika key sama dengan nilai tengah
            if (arr[curIn] == key) {
                return curIn; 
        // jika key lebih besar dari nilai tengah maka kita mencari dari nilai tengah+1 samapai batasAtas
            } else if (arr[curIn] < key) {
                batasBAwah = curIn + 1; 
        //jika key lebih kecil dari nilai tengah maka kita mencari key dari batasBawah sampai nilai tengah-1
            } else {
                batasAtas = curIn - 1; 
            }
        }
        // jika key tidak ditemukan
        return -1; 
    }

    public static void main(String[] args) {
        int[] orderedArray = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19};
        int value = 7;
        MethodFind obj=new MethodFind();
        int index =obj.Find(orderedArray, value);
        if (index != -1) {
            System.out.println(value + " berada di index: " + index);
        } else {
            System.out.println(value + "tidak ada di array.");
        }
    }
}
