package finance_planner.model;

import java.time.LocalDateTime;

public class TransactionFilter {
    private TransactionType type;
    private Integer categoryId;
    private LocalDateTime from;
    private LocalDateTime to;

    public TransactionFilter() { }

    public TransactionFilter(TransactionType type, Integer categoryId, LocalDateTime from, LocalDateTime to) {
        this.type = type;
        this.categoryId = categoryId;
        this.from = from;
        this.to = to;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public LocalDateTime getFrom() {
        return from;
    }

    public void setFrom(LocalDateTime from) {
        this.from = from;
    }

    public LocalDateTime getTo() {
        return to;
    }

    public void setTo(LocalDateTime to) {
        this.to = to;
    }
}
