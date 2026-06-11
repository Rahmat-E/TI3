
public class HighArray {
    private int[]arr;
    private int nElemen;
    
    public HighArray(int max){
        arr=new int[max];
        nElemen=0;
    }
    
    public void insert(int value) {
        arr[nElemen] = value;
        nElemen++;
        }
    
    public boolean find(int key){
        int i=0;
        for(i=0;i<nElemen;i++){
            if(arr[i]==key){
                break;
            }
        }
        if(i==nElemen){
            return false;
        }else{
            return true;
        }
    }
    
    public boolean delete(int value){
        int i;
        for(i=0;i<nElemen;i++){
            if(value==arr[i]){
                break;
            }
        }
        if(i==nElemen){
            return false;
        }else{
            for(int j=i;j<nElemen;j++){
                arr[j]=arr[j+1];
            }
            nElemen--;
            return true;
        }
        
    }
    
    public void display(){
        for(int i=0;i<nElemen;i++){
            System.out.print(arr[i]+" ");
        }System.out.println("");
    }
    
    public int size(){
        return nElemen;
    }

    public void BubbleSort(){
        int batas,i;
        int Looping=0;
        for(batas=nElemen-1;batas>0;batas--){
            for(i=0;i<batas;i++){
                if(arr[i]>arr[i+1]){
                    swap(i,i+1);
                    }
                    System.out.println("Looping ke-" + (Looping + 1));
                    display();
                    Looping++;
                if (Looping == 10) {
                return;
                }
            }
        }
    }
    
    public void swap(int one,int  two){
        int temp=arr[one];
        arr[one]=arr[two];
        arr[two]=temp;
    }
}












