public class MenaraHanoi {

    public static void doMenara(int Lingkaran, char asal, char tujuan, char bantu) {
        if (Lingkaran == 1) {
            System.out.println("Pindahkan Lingkaran 1 dari " + asal + " ke " + tujuan);
            return;
        }
        doMenara(Lingkaran - 1, asal, bantu, tujuan);
        System.out.println("Pindahkan Lingkaran " + Lingkaran + " dari " + asal + " ke " + tujuan);
        doMenara(Lingkaran - 1, bantu, tujuan, asal);
    }

    public static void main(String[] args) {
        int jumlahLingkaran = 3; 
        doMenara(jumlahLingkaran, 'A', 'C', 'B');
    }
}
