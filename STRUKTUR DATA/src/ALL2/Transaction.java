package ALL2;

import java.sql.Timestamp;

public class Transaction {
    private int id;  // ID transaksi
    private double amount;  // Jumlah uang
    private String description;  // Deskripsi transaksi
    private Timestamp date;  // Tanggal transaksi
    private Enum<?> category;  // Kategori transaksi (pemasukan atau pengeluaran)
    private String transactionType;  // Jenis transaksi: "Income" atau "Expense"

    // Constructor
    public Transaction(int id, double amount, String description, Timestamp date, Enum<?> category, String transactionType) {
        this.id = id;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.category = category;
        this.transactionType = transactionType;
    }

    // Getter dan Setter
    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public Timestamp getDate() {
        return date;
    }

    public Enum<?> getCategory() {
        return category;
    }

    public String getTransactionType() {
        return transactionType;
    }

    @Override
    public String toString() {
        // Format category name (IncomeCategory or ExpenseCategory)
        String categoryName = category instanceof IncomeCategory ?
                ((IncomeCategory) category).getCategoryName() :
                category instanceof ExpenseCategory ?
                        ((ExpenseCategory) category).getCategoryName() :
                        "Unknown Category";

        // Simple output: Total, Description, Category, Transaction Type
        return String.format(
                "Total        : Rp%.2f\n" +
                "Deskripsi    : %s\n" +
                "Kategory     : %s\n",
                amount, description, categoryName
        );
    }
}

