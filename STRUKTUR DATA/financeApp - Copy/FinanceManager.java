public class FinanceManager {
    private LinkedListMethod incomeTransactions;
    private LinkedListMethod expenseTransactions;

    public FinanceManager() {
        incomeTransactions = new LinkedListMethod();
        expenseTransactions = new LinkedListMethod();
    }

    // Menambahkan transaksi pemasukan
    public void addIncomeTransaction(Transaction transaction) {
        incomeTransactions.add(transaction);
    }
    
    // Menambahkan transaksi pengeluaran
    public void addExpenseTransaction(Transaction transaction) {
        expenseTransactions.add(transaction);
    }

    // Menghitung total pemasukan
    public double getTotalIncome() {
        double total = 0;
        Node current = incomeTransactions.head;
        while (current != null) {
            total += current.data.getAmount();
            current = current.next;
        }
        return total;
    }
    
    // Menghitung total pengeluaran
    public double getTotalExpense() {
        double total = 0;
        Node current = expenseTransactions.head;
        while (current != null) {
            total += current.data.getAmount();
            current = current.next;
        }
        return total;
    }

    // Menghitung saldo
    public double getCurrentBalance() {
        return getTotalIncome() - getTotalExpense();
    }

    public void showIncomeByCategory(IncomeCategory category) {
        boolean found = false;
        Node current = incomeTransactions.head;
        while (current != null) {
            if (current.data.getCategory() == category) {
                System.out.println(current.data);
                found = true;
            }
            current = current.next;
        }
        if (!found) {
            System.out.println("Tidak ada catatan dalam kategori: " + category.getCategoryName());
        }
    }

    public void showExpenseByCategory(ExpenseCategory category) {
        boolean found = false;
        Node current = expenseTransactions.head;
        while (current != null) {
            if (current.data.getCategory() == category) {
                System.out.println(current.data);
                found = true;
            }
            current = current.next;
        }
        if (!found) {
            System.out.println("Tidak ada catatan dalam kategori: " + category.getCategoryName());
        }
    }
}
