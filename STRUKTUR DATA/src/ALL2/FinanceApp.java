package ALL2;

import java.sql.Timestamp;
import java.util.Scanner;

public class FinanceApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FinanceManager manager = new FinanceManager();
        
        while (true) {
            System.out.println("Pilih aksi: ");
            System.out.println("1. Tambah Pemasukan");
            System.out.println("2. Tambah Pengeluaran");
            System.out.println("3. Lihat Total Pemasukan dan Pengeluaran");
            System.out.println("4. Lihat Saldo");
            System.out.println("5. Lihat Pemasukan per Kategori");
            System.out.println("6. Lihat Pengeluaran per Kategori");
            System.out.println("7. Keluar");

            int choice = scanner.nextInt();
            scanner.nextLine();  // Membersihkan newline character

            switch (choice) {
                case 1: // Tambah Pemasukan
                    System.out.println("Masukkan deskripsi pemasukan: ");
                    String incomeDesc = scanner.nextLine();
                    System.out.println("Masukkan jumlah pemasukan: ");
                    double incomeAmount = scanner.nextDouble();
                    System.out.println("Pilih kategori: 1. Gaji 2. Penghasilan Tambahan 3. Hadiah 4. Lainnya");
                    int incomeCategoryChoice = scanner.nextInt();
                    IncomeCategory incomeCategory = IncomeCategory.values()[incomeCategoryChoice - 1];
                    Transaction incomeTransaction = new Transaction(
                            0, incomeAmount, incomeDesc, new Timestamp(System.currentTimeMillis()), incomeCategory, "Income");
                    manager.addIncomeTransaction(incomeTransaction);
                    break;
                
                case 2: // Tambah Pengeluaran
                    System.out.println("Masukkan deskripsi pengeluaran: ");
                    String expenseDesc = scanner.nextLine();
                    System.out.println("Masukkan jumlah pengeluaran: ");
                    double expenseAmount = scanner.nextDouble();
                    System.out.println("Pilih kategori: 1. Makanan 2. Transportasi 3. Tagihan 4. Hiburan 5. Lainnya");
                    int expenseCategoryChoice = scanner.nextInt();
                    ExpenseCategory expenseCategory = ExpenseCategory.values()[expenseCategoryChoice - 1];
                    Transaction expenseTransaction = new Transaction(
                            0, expenseAmount, expenseDesc, new Timestamp(System.currentTimeMillis()), expenseCategory, "Expense");
                    manager.addExpenseTransaction(expenseTransaction);
                    break;
                
                case 3: // Lihat Total Pemasukan dan Pengeluaran
                    System.out.println("Total Pemasukan: " + manager.getTotalIncome());
                    System.out.println("Total Pengeluaran: " + manager.getTotalExpense());
                    break;
                
                case 4: // Lihat Saldo
                    System.out.println("Saldo Saat Ini: " + manager.getCurrentBalance());
                    break;

                    case 5: // Lihat Pemasukan per Kategori
                    System.out.println("Pilih kategori pemasukan: 1. Gaji 2. Penghasilan Tambahan 3. Hadiah 4. Lainnya");
                    int incomeCatChoice = scanner.nextInt();
                    IncomeCategory incomeCat = IncomeCategory.values()[incomeCatChoice - 1];
                    manager.showIncomeByCategory(incomeCat);
                    break;
                
                case 6: // Lihat Pengeluaran per Kategori
                    System.out.println("Pilih kategori pengeluaran: 1. Makanan 2. Transportasi 3. Tagihan 4. Hiburan 5. Lainnya");
                    int expenseCatChoice = scanner.nextInt();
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

