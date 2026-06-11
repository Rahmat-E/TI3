import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class FinanceApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("#,###.##");
        FinanceManager manager = new FinanceManager();

        while (true) {
            System.out.println("\nPilih : ");
            System.out.println("1. Tambah Pemasukan");
            System.out.println("2. Tambah Pengeluaran");
            System.out.println("3. Lihat Total Pemasukan dan Pengeluaran");
            System.out.println("4. Lihat Saldo");
            System.out.println("5. Lihat Pemasukan per Kategori");
            System.out.println("6. Lihat Pengeluaran per Kategori");
            System.out.println("7. Keluar");
            System.out.print("fitur: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1: // Tambah Pemasukan
                    System.out.print("Masukkan deskripsi pemasukan: ");
                    String incomeDesc = scanner.nextLine();
                    double incomeAmount = 0;
                    // Validasi untuk jumlah pemasukan
                    while (true) {
                        try {
                            System.out.print("Masukkan jumlah pemasukan: ");
                            incomeAmount = scanner.nextDouble();  // Mengambil input jumlah pemasukan sebagai double
                            scanner.nextLine();  
                            if (incomeAmount <= 0) {
                                System.out.println("Jumlah pemasukan tidak bisa negatif dan nol. Silakan coba lagi.");
                                continue;
                            }
                            break;  // Keluar dari loop jika input valid
                        } catch (InputMismatchException e) {
                            System.out.println("Input tidak valid. Harap masukkan angka yang benar.");
                            scanner.nextLine(); // Clear invalid input
                        }
                    }
                    scanner.nextLine();  // Clear newline
                    System.out.println("Pilih kategori: 1. Gaji 2. Penghasilan Tambahan 3. Hadiah 4. Lainnya");
                    int incomeCategoryChoice = scanner.nextInt();
                    IncomeCategory incomeCategory = IncomeCategory.values()[incomeCategoryChoice - 1];
                    Transaction incomeTransaction = new Transaction(
                            incomeAmount, incomeDesc, incomeCategory,LocalDate.now());
                    manager.addIncomeTransaction(incomeTransaction);
                    break;
                    
                case 2: // Tambah Pengeluaran
                    System.out.println("Masukkan deskripsi pengeluaran: ");
                    String expenseDesc = scanner.nextLine();
                    double expenseAmount = 0;
                    // Validasi untuk jumlah pengeluaran
                    while (true) {
                        try {
                            System.out.print("Masukkan jumlah pengeluaran: ");
                            expenseAmount = scanner.nextDouble(); 
                            if (expenseAmount <= 0) {
                                System.out.println("Jumlah pengeluaran tidak bisa negatif dan nol. Silakan coba lagi.");
                                continue;
                            }
                            break; 
                        } catch (InputMismatchException e) {
                            System.out.println("Input tidak valid. Harap masukkan angka yang benar.");
                        }
                    }
                    System.out.println("Pilih kategori: 1. Makanan 2. Transportasi 3. Tagihan 4. Hiburan 5. Lainnya");
                    int expenseCategoryChoice = scanner.nextInt();
                    ExpenseCategory expenseCategory = ExpenseCategory.values()[expenseCategoryChoice - 1];
                    Transaction expenseTransaction = new Transaction(
                        expenseAmount, expenseDesc, expenseCategory,LocalDate.now());
                    manager.addExpenseTransaction(expenseTransaction);
                    break;

                case 3: // Lihat Total Pemasukan dan Pengeluaran
                    double totalIncome = manager.getTotalIncome();
                    double totalExpense = manager.getTotalExpense();
                    String formattedIncome = df.format(totalIncome);
                    String formattedExpense = df.format(totalExpense);
                    System.out.println("Total Pemasukan: " + formattedIncome);
                    System.out.println("Total Pengeluaran: " + formattedExpense);
                    break;

                case 4: // Lihat Saldo
                    double currentBalance = manager.getCurrentBalance();
                    String formattedBalance = df.format(currentBalance);
                    System.out.println("Saldo Saat Ini: " + formattedBalance);
                    break;

                case 5: // Lihat Pemasukan per Kategori
                    System.out.println("Pilih kategori pemasukan: 1. Gaji 2. Penghasilan Tambahan 3. Hadiah 4. Lainnya");
                    int incomeCatChoice = scanner.nextInt();
                    IncomeCategory incomeCat = IncomeCategory.values()[incomeCatChoice - 1];
                    manager.showIncomeByCategory(incomeCat);
                    break;

                case 6: // Lihat Pengeluaran per Kategori
                    System.out.println("Pilih kategori pengeluaran: 1. Makanan 2. Transportasi 3. Tagihan 4. Hiburan 5. Lainnya");
                    int expenseCatChoice = scanner.nextInt();//1
                    ExpenseCategory expenseCat = ExpenseCategory.values()[expenseCatChoice - 1];
                    manager.showExpenseByCategory(expenseCat);
                    break;

                case 7: // Keluar
                    System.out.println("Terima kasih! Sampai jumpa.");
                    return;
            }
        }
    }
}
