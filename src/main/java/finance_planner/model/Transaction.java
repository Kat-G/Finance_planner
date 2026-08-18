package finance_planner.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;
    private double amount;
    private LocalDateTime date;
    private String comment;
    @Enumerated(EnumType.STRING)
    private TransactionType type;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    public Transaction() { }

    public Transaction(Account account, double amount, String comment, TransactionType transactionType, Category category) {
        this.account = account;
        this.amount = amount;
        this.date = LocalDateTime.now();
        this.comment = comment;
        this.type = transactionType;
        this.category = category;
    }

    public Transaction(
            Account account,
            double amount,
            LocalDateTime date,
            String comment,
            TransactionType transactionType,
            Category category) {

        this.account = account;
        this.amount = amount;
        this.date = date;
        this.comment = comment;
        this.type = transactionType;
        this.category = category;
    }

    public int getId() {return id;}
    public void setId(int id) {this.id = id;}

    public Account getAccount() {return account;}
    public void setAccount(Account account) {this.account = account;}

    public double getAmount() {return amount;}
    public void setAmount(double amount) {this.amount = amount;}

    public LocalDateTime getDate() {return date;}
    public void setDate(LocalDateTime date) {this.date = date;}

    public String getComment() {return comment;}
    public void setComment(String comment) {this.comment = comment;}

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    public TransactionType getType() { return type; }
    public void setType(TransactionType type) { this.type = type; }
}
