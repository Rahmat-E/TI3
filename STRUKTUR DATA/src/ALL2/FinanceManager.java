package ALL2;

import java.util.LinkedList;

public class FinanceManager {
    private LinkedList<Transaction> incomeTransactions;  // Daftar pemasukan
    private LinkedList<Transaction> expenseTransactions;  // Daftar pengeluaran

    public FinanceManager() {
        incomeTransactions = new LinkedList<>();
        expenseTransactions = new LinkedList<>();
    }

    // Menambah transaksi pemasukan
    public void addIncomeTransaction(Transaction transaction) {
        incomeTransactions.add(transaction);
    }

    // Menambah transaksi pengeluaran
    public void addExpenseTransaction(Transaction transaction) {
        expenseTransactions.add(transaction);
    }

    // Menghitung total pemasukan
    public double getTotalIncome() {
        double total = 0;
        for (Transaction t : incomeTransactions) {
            total += t.getAmount();
        }
        return total;
    }

    // Menghitung total pengeluaran
    public double getTotalExpense() {
        double total = 0;
        for (Transaction t : expenseTransactions) {
            total += t.getAmount();
        }
        return total;
    }

    // Menghitung saldo saat ini
    public double getCurrentBalance() {
        return getTotalIncome() - getTotalExpense();
    }

    // Menampilkan semua pemasukan
    public void showAllIncome() {
        for (Transaction t : incomeTransactions) {
            System.out.println(t);
        }
    }

    // Menampilkan semua pengeluaran
    public void showAllExpense() {
        for (Transaction t : expenseTransactions) {
            System.out.println(t);
        }
    }

    // Menampilkan pemasukan per kategori
    // Menampilkan pemasukan per kategori
public void showIncomeByCategory(IncomeCategory category) {
    for (Transaction t : incomeTransactions) {
        if (t.getCategory() instanceof IncomeCategory) {
            IncomeCategory incomeCategory = (IncomeCategory) t.getCategory();
            if (incomeCategory.equals(category)) {
                System.out.println(t);
            }
        }
    }
}

// Menampilkan pengeluaran per kategori
public void showExpenseByCategory(ExpenseCategory category) {
    for (Transaction t : expenseTransactions) {
        if (t.getCategory() instanceof ExpenseCategory) {
            ExpenseCategory expenseCategory = (ExpenseCategory) t.getCategory();
            if (expenseCategory.equals(category)) {
                System.out.println(t);
            }
        }
    }
}

}

