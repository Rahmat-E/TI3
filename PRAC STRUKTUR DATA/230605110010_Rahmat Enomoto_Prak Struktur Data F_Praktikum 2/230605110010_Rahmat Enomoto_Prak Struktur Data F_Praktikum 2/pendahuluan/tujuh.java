public class tujuh {
    public void insertionSort(int arr[]){
        int i,curIn;
        int nElemen=arr.length;

        for(curIn=1;curIn<nElemen;curIn++){//1, 1<6;1++   {2,3,0,6,5,1}|| 2<6 2++
            int temp=arr[curIn];//temp=3//temp=0
            i=curIn;            //i=1//i=2
            while(i>0&&arr[i-1]>=temp){//1>0,arr[0]=2>=3//2>0,3>=2
                arr[i]=arr[i-1];//0=3
                i--;//i=1
                System.out.print("array sebelum pergeseran: ");
                for (int j = 0; j < arr.length; j++) {
                    System.out.print(arr[j]+" ");
                }System.out.println();
            }
            arr[i]=temp;//3=0
            System.out.print("array setelah penyisipan: ");
            for (int j = 0; j < arr.length; j++) {
            System.out.print(arr[j]+" ");
            }System.out.println();
        }
    }

    public static void main(String[] args) {
        int arr[]={2,3,0,6,5,1};
        tujuh obj=new tujuh();
        obj.insertionSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
