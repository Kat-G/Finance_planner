package finance_planner.service;

import finance_planner.model.*;
import finance_planner.repositories.AccountRepository;
import finance_planner.repositories.CategoryRepository;
import finance_planner.repositories.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FinanceService {
    private final AccountRepository accountRepository;
    private final CategoryRepository categoryRepository;
    private final TransactionRepository transactionRepository;

    public FinanceService(AccountRepository accountRepository,
                          CategoryRepository categoryRepository,
                          TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.categoryRepository = categoryRepository;
    }

    public Account createAccount(String name) {
        Account account = new Account(name);
        accountRepository.create(account);
        return account;
    }

    public Account getAccount(int accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new IllegalArgumentException("Account not found"));
    }

    public List<Account> getAccounts() {
        return accountRepository.findAll();
    }

    public Category createCategory(String name) {
        Category category = new Category(name);
        categoryRepository.create(category);
        return category;
    }

    private Category getCategory(int categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
    }

    public Transaction addTransaction(int accountId, double amount, String comment, TransactionType type, int categoryId) {
        Account account = getAccount(accountId);
        Category category = getCategory(categoryId);
        Transaction transaction = new Transaction(account, amount, comment, type, category);
        transactionRepository.create(transaction);
        if (type == TransactionType.INCOME) {
            account.setBalance(account.getBalance() + amount);
        } else {
            account.setBalance(account.getBalance() - amount);
        }
        accountRepository.update(account);
        return transaction;
    }

    public double getBalance(int accountId) {
        Account account = getAccount(accountId);
        return account.getBalance();
    }

    public List<Category> getCategories() {
        return categoryRepository.findAll();
    }

    private TransactionDTO mapToDto(Transaction transaction) {
        return new TransactionDTO(
                transaction.getAmount(),
                transaction.getDate(),
                transaction.getComment(),
                transaction.getType(),
                transaction.getCategory().getName()
        );
    }

    public List<TransactionDTO> getTransactions(
            int accountId,
            TransactionFilter filter) {

        List<Transaction> transactions =
                transactionRepository.findTransactions(
                        accountId, filter
                );

        return transactions.stream()
                .map(this::mapToDto)
                .toList();
    }

    // добавить Stream API
    public StatisticsDTO getStatistics(int accountId, TransactionFilter filter) {

        List<Transaction> transactions =
                transactionRepository.findTransactions(
                        accountId,
                        filter
                );

        double expenses = transactions.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .mapToDouble(Transaction::getAmount)
                .sum();

        double income = transactions.stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .mapToDouble(Transaction::getAmount)
                .sum();

        return new StatisticsDTO(income, expenses);
    }

    public List<CategoryStatisticsDTO> getExpensesByCategory(
            int accountId,
            TransactionFilter filter) {

        List<Transaction> transactions =
                transactionRepository.findTransactions(accountId, filter);

        Map<String, Double> statistics = new HashMap<>();

        for (Transaction transaction : transactions) {

            if (transaction.getType() != TransactionType.EXPENSE) {
                continue;
            }

            String categoryName = transaction.getCategory().getName();

            statistics.merge(
                    categoryName,
                    transaction.getAmount(),
                    Double::sum
            );
        }

        List<CategoryStatisticsDTO> result = new ArrayList<>();

        for (Map.Entry<String, Double> entry : statistics.entrySet()) {
            result.add(
                    new CategoryStatisticsDTO(
                            entry.getKey(),
                            entry.getValue()
                    )
            );
        }

        return result;
    }
}
