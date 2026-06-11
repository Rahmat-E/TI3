public class TigaMain {
    public static void main(String[] args) {
        Tiga segitiga=new Tiga();
        System.out.println("Bilangan segitiga 1-10:");
        for (int i = 1; i <= 10; i++) {
            System.out.print(segitiga.bilanganSegitiga(i)+", ");
        }
    }
}
