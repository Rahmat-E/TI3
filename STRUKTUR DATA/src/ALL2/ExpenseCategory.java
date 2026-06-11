package ALL2;
public enum ExpenseCategory {
    FOOD("Makanan"),
    TRANSPORTATION("Transportasi"),
    BILLS("Tagihan"),
    ENTERTAINMENT("Hiburan"),
    OTHER("Lainnya");

    private String categoryName;

    ExpenseCategory(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryName() {
        return categoryName;
    }
}

