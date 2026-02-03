package springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import springboot.model.BankAccount;
import springboot.service.BankAccountService;

@RestController
@RequestMapping("/accounts")
public class BankAccountController {

    @Autowired
    private BankAccountService service;

    @PostMapping
    public BankAccount createAccount(@RequestBody BankAccount account) {
        return service.createAccount(account);
    }

    @PutMapping("/{id}/deposit/{amount}")
    public BankAccount deposit(@PathVariable Long id, @PathVariable Double amount) {
        return service.deposit(id, amount);
    }

    @PutMapping("/{id}/withdraw/{amount}")
    public BankAccount withdraw(@PathVariable Long id, @PathVariable Double amount) {
        return service.withdraw(id, amount);
    }

    @GetMapping("/{id}/balance")
    public Double balance(@PathVariable Long id) {
        return service.getBalance(id);
    }
}
