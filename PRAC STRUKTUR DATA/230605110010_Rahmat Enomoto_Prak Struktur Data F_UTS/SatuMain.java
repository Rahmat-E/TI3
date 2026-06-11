public class SatuMain {
    public static void main(String[] args) {
        Satu sorting = new Satu();
        String[] Data = {"ayam", "sapi", "kambing", "domba", "kucing", "anjing", "cacing", "naga", "semut", "cicak"};
        
        System.out.println("Data awal:");
        System.out.println(java.util.Arrays.toString(Data));
        sorting.StringDescending(Data);
        System.out.println("Data sorting (descending):");
        System.out.println(java.util.Arrays.toString(Data));
    }
}
