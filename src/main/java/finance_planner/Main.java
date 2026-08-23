package finance_planner;

import finance_planner.model.*;
import finance_planner.repositories.AccountRepository;
import finance_planner.repositories.CategoryRepository;
import finance_planner.repositories.TransactionRepository;
import finance_planner.service.FinanceService;

import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        AccountRepository accountRepository = new AccountRepository();
        CategoryRepository categoryRepository = new CategoryRepository();
        TransactionRepository transactionRepository = new TransactionRepository();

        FinanceService service = new FinanceService(
                accountRepository,
                categoryRepository,
                transactionRepository
        );

        // =========================
        // 1. Создаём аккаунт
        // =========================

        Account account = service.createAccount("Katya");

        System.out.println("Account created:");
        System.out.println("id = " + account.getId());
        System.out.println("name = " + account.getName());
        System.out.println();


        // =========================
        // 2. Создаём категории
        // =========================

        Category salary = service.createCategory("Salary");
        Category food = service.createCategory("Food");
        Category transport = service.createCategory("Transport");

        System.out.println("Categories:");
        System.out.println(salary.getName());
        System.out.println(food.getName());
        System.out.println(transport.getName());
        System.out.println();


        // =========================
        // 3. Добавляем транзакции
        // =========================

        service.addTransaction(
                account.getId(),
                50000,
                "July salary",
                TransactionType.INCOME,
                salary.getId()
        );

        service.addTransaction(
                account.getId(),
                1250,
                "Pizza",
                TransactionType.EXPENSE,
                food.getId()
        );

        service.addTransaction(
                account.getId(),
                500,
                "Groceries",
                TransactionType.EXPENSE,
                food.getId()
        );

        service.addTransaction(
                account.getId(),
                1000,
                "Taxi",
                TransactionType.EXPENSE,
                transport.getId()
        );

        System.out.println("Balance:");
        System.out.println(service.getBalance(account.getId()));
        System.out.println();


        // =========================
        // 4. Все транзакции
        // =========================

        System.out.println("All transactions:");

        for (TransactionDTO transaction :
                service.getTransactions(account.getId(), new TransactionFilter())) {

            System.out.println(transaction);
        }

        System.out.println();


        // =========================
        // 5. Общая статистика
        // =========================

        TransactionFilter filter = new TransactionFilter();

        StatisticsDTO statistics =
                service.getStatistics(account.getId(), filter);

        System.out.println("Statistics:");
        System.out.println(statistics);

        System.out.println();


        // =========================
        // 6. Расходы по категориям
        // =========================

        System.out.println("Expenses by category:");

        List<CategoryStatisticsDTO> categoryStatistics =
                service.getExpensesByCategory(
                        account.getId(),
                        filter
                );

        for (CategoryStatisticsDTO categoryStatistic :
                categoryStatistics) {

            System.out.println(categoryStatistic);
        }

        System.out.println();

        // =========================
        // 7. Фильтрация
        // =========================

        Transaction oldExpense = new Transaction(
                account,
                3000,
                LocalDateTime.now().minusMonths(2),
                "Old purchase",
                TransactionType.EXPENSE,
                food
        );

        transactionRepository.create(oldExpense);

        statistics =
                service.getStatistics(account.getId(), filter);

        System.out.println("Statistics:");
        System.out.println(statistics);

        System.out.println("Statistics for filtered period:");

        LocalDateTime from = LocalDateTime.now().minusDays(1);

        TransactionFilter lastDayFilter =
                new TransactionFilter(null, null, from, null);

        StatisticsDTO filteredStatistics =
                service.getStatistics(
                        account.getId(),
                        lastDayFilter
                );

        System.out.println(filteredStatistics);


    }
}
