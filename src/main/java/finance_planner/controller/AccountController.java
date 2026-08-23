package finance_planner.controller;

import finance_planner.dto.CreateAccountRequest;
import finance_planner.model.Account;
import finance_planner.service.FinanceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final FinanceService financeService;

    public AccountController(FinanceService financeService) {
        this.financeService = financeService;
    }

    @GetMapping("/{accountId}/balance")
    public double getBalance(@PathVariable int accountId) {
        return financeService.getBalance(accountId);
    }

    @PostMapping
    public Account createAccount(@RequestBody CreateAccountRequest request) {
        return financeService.createAccount(request.getName());
    }

    @GetMapping("/{accountId}")
    public Account getAccount(@PathVariable int accountId) {
        return financeService.getAccount(accountId);
    }

    @GetMapping
    public List<Account> getAccounts() {
        return financeService.getAccounts();
    }
}