public class Transaction {
    private double amount;
    private String description;
    private Enum<?> category;  
    
    // Constructor
    public Transaction(double amount, String description, Enum<?> category) {
        this.amount = amount;
        this.description = description;
        this.category = category;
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

    @Override
    public String toString() {
        String categoryName = category instanceof IncomeCategory ? 
                ((IncomeCategory) category).getCategoryName() : category instanceof ExpenseCategory ? 
                        ((ExpenseCategory) category).getCategoryName() : "Unknown Category";

        return String.format(
                "Total        : Rp%.2f\n" +
                "Deskripsi    : %s\n" +
                "Kategori     : %s\n",
                amount, description, categoryName
        );
    }
}
