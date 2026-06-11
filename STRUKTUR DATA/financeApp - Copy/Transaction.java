import java.time.LocalDate;

public class Transaction {
    private double amount;
    private String description;
    private Enum<?> category;
    private LocalDate transactionDate;  
    
    // Constructor
    public Transaction(double amount, String description, Enum<?> category, LocalDate transactionDate) {
        this.amount = amount;
        this.description = description;
        this.category = category;
        this.transactionDate = LocalDate.now();  
    }

    // Getters
    public double getAmount() {
        return amount;
    }
    
    public String getDescription() {
        return description;
    }

    public Enum<?> getCategory() {
        return category;
    }

    public LocalDate getTransactionDate() { 
        return transactionDate;
    }

    @Override
    public String toString() {
        String categoryName = category instanceof IncomeCategory ? 
                ((IncomeCategory) category).getCategoryName() : category instanceof ExpenseCategory ? 
                        ((ExpenseCategory) category).getCategoryName() : "Unknown Category";

        return String.format(
                "Tanggal      : %s\n" +
                "Total        : Rp%.2f\n" +
                "Deskripsi    : %s\n" +
                "Kategori     : %s\n",
                transactionDate, amount, description, categoryName
        );
    }
}
