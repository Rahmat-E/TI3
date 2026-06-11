package ALL2;

public enum IncomeCategory {
    SALARY("Gaji"),
    ADDITIONAL_INCOME("Penghasilan Tambahan"),
    GIFT("Hadiah"),
    OTHER("Lainnya");

    private String categoryName;

    IncomeCategory(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryName() {
        return categoryName;
    }
}

