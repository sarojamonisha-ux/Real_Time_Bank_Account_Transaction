package springboot.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springboot.model.BankAccount;
import springboot.repository.BankAccountRepository;

@Service
public class BankAccountService {

    @Autowired
    private BankAccountRepository repo;

    // Create account
    public BankAccount createAccount(BankAccount account) {
        account.setBalance(0.0);
        account.setStatus("SUCCESS");
        return repo.save(account);
    }

    // Deposit money
    public BankAccount deposit(Long id, Double amount) {
        BankAccount acc = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        acc.setBalance(acc.getBalance() + amount);
        acc.setLastTransactionType("DEPOSIT");
        acc.setLastTransactionAmount(amount);
        acc.setLastTransactionAt(LocalDateTime.now());
        acc.setStatus("SUCCESS");

        return repo.save(acc);
    }

    // Withdraw money
    public BankAccount withdraw(Long id, Double amount) {
        BankAccount acc = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (acc.getBalance() < amount) {
            throw new RuntimeException("Insufficient Balance");
        }

        acc.setBalance(acc.getBalance() - amount);
        acc.setLastTransactionType("WITHDRAW");
        acc.setLastTransactionAmount(amount);
        acc.setLastTransactionAt(LocalDateTime.now());
        acc.setStatus("SUCCESS");

        return repo.save(acc);
    }

    // Balance inquiry
    public Double getBalance(Long id) {
        BankAccount acc = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        return acc.getBalance();
    }
}

