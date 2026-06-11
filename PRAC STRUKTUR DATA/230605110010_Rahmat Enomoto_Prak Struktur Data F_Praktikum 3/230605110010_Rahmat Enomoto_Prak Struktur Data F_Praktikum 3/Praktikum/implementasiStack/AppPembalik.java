public class AppPembalik {
    public static void main(String[] args) {
        System.out.println(">> katanya.....");
        String input = "kasur";
        System.out.println("\t"+input);
        pembalik obj = new pembalik(input);
        String output = obj.balik();
        System.out.println(">> dibalik jadi");
        System.out.println("\t"+output);
    }
}