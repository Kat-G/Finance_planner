package finance_planner.model;

public class StatisticsDTO {

    private double income;
    private double expenses;
    private double netResult;

    public StatisticsDTO(double income, double expenses) {
        this.income = income;
        this.expenses = expenses;
        this.netResult = income - expenses;
    }

    public double getIncome() {
        return income;
    }

    public double getExpenses() {
        return expenses;
    }

    public double getNetResult() {
        return netResult;
    }

    @Override
    public String toString() {
        return """
                Income: %.2f
                Expenses: %.2f
                Net result: %.2f
                """.formatted(income, expenses, netResult);
    }
}