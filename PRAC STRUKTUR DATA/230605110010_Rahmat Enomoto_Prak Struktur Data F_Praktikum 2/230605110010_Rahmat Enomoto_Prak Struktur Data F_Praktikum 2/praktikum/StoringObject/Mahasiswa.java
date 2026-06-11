package StoringObject;

public class Mahasiswa {
    private  long angka;
    
    

    public Mahasiswa(long angka){
        this.angka=angka;
    }

    public void displayMhs(){
        System.out.print(angka+" ");
    }

    public long getAngka(){
        return angka;
    }
}
