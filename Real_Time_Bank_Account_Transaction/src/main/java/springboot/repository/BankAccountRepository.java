package springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import springboot.model.BankAccount;

public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {
}