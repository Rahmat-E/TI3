public class MethodInsert {
    // Method untuk melakukan insert pada ordered array
    public void insert(int[] arr, int value) {
        int nElemen = 0; // Menghitung jumlah elemen dalam array yang sudah terisi+1
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]== 0){
                nElemen=i+1;
                break;
            }
        }
        // Menemukan posisi yang tepat untuk menyisipkan value
        int posisi = 0;
        for(int i=0;i<nElemen;i++){
            if(value<arr[i]){
                posisi=i;
                break;
            }
        }
        // menggeser arr
        for(int i=nElemen;i>posisi;i--){//i=7;7>4;7--
            arr[i]=arr[i-1];
        }
        // mengisi value
        arr[posisi]=value;
    }
    public static void main(String[] args) {
        int arr[]=new int[10];
        arr[0]=15;
        arr[1]=30;
        arr[2]=45;
        arr[3]=53;
        arr[4]=77;
        arr[5]=79;
        arr[6]=81;
        
        MethodInsert obj=new MethodInsert();
        
        obj.insert(arr, 66);
        
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }System.out.println("");
    }
}

