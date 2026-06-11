package StoringObject;

public class DataArrayApp {
    public static void main(String[] args) {
        int maxsize=100;
        DataArray arr;
        arr=new DataArray(maxsize);
        arr.insert(16650200,"jundi","malang");
        arr.insert(16650210,"ahmad","sidoarjo");
        arr.insert(16650220,"ismail","banyuwangi");
        arr.insert(16650230,"sofi","semarang");
        arr.insert(16650240,"dinda","bandung");
        arr.insert(16650250,"rais","ambon");
        arr.insert(16650260,"helmi","madura");
        arr.insert(16650270,"agung","madiun");
        arr.insert(16650280,"arina","malang");
        
        arr.diplayArray();
        long searchKey=16650270;
        Mahasiswa mhs=arr.Find(searchKey);
        if(mhs!=null){
            System.out.println("\nKetemu");
            mhs.displayMhs();
        }else{
            System.out.println("ga ketemu "+searchKey);
        }

        searchKey=16650240;
        System.out.println("\nHapus nim "+searchKey);
        arr.delete(searchKey);

        arr.diplayArray();

    }
}
