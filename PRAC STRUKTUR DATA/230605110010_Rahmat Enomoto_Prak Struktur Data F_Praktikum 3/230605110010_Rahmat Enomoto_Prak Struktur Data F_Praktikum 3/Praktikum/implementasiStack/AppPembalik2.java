import java.util.Scanner;

public class AppPembalik2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input;
        do {
            System.out.print("Masukkan kata: ");
            input = scanner.nextLine();

            if (!input.isEmpty()) {
                pembalik obj = new pembalik(input);
                String output = obj.balik();
                System.out.println("kebalikan: " + output);
            }
        } while (!input.isEmpty());

        scanner.close();
    }
}