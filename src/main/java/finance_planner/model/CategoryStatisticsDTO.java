package finance_planner.model;

public class CategoryStatisticsDTO {

    private String categoryName;
    private double amount;

    public CategoryStatisticsDTO(String categoryName, double amount) {
        this.categoryName = categoryName;
        this.amount = amount;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return categoryName + ": " + amount;
    }
}