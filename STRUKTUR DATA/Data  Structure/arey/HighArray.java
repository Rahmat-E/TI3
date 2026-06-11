public class HighArray {
    private int [] arr;
    private int nElemen;

    public HighArray(int max){
        arr=new int[max];
        nElemen=0;
    }

    public void insert(int value){
        arr[nElemen]=value;
        nElemen++;
    }

    public boolean find(int key){
        int j;
        for (j = 0; j < nElemen; j++) {
            if(arr[j]==key){
                break;
            }
        }
        if(j==nElemen){
            return false;
        }else{
            return true;
        }
    }
    
    public boolean delete(int value){
        int j;
        for (j = 0; j < arr.length; j++) {
            if(value==arr[j]){
                break;
            }
        }
        if (j==nElemen){
            return false;
        }else{
            for(int k=j;k<nElemen;k++){
                arr[k]=arr[k+1];
            }
            nElemen--;
            return true;
        }
    }
}
