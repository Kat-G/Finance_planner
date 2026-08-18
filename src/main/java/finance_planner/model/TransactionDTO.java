package finance_planner.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TransactionDTO {
    private final double amount;
    private final LocalDateTime date;
    private final String comment;
    private final TransactionType type;
    private final String categoryName;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    public TransactionDTO(double amount, LocalDateTime date, String comment, TransactionType type, String category) {
        this.amount = amount;
        this.date = date;
        this.comment = comment;
        this.type = type;
        this.categoryName = category;
    }

    @Override
    public String toString() {
        String text = "{" + date.format(FORMATTER) +" | " + categoryName+ " | ";
        if (type == TransactionType.EXPENSE) {
            text += "-";
        }
        text += amount + " | " + comment + "}";
        return text;
    }

    public LocalDateTime getDate() {
        return date;
    }
}
