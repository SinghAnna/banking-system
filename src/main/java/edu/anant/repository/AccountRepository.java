package edu.anant.repository;

import edu.anant.entity.Account;
import edu.anant.enums.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountNumber(String accountNumber);

    List<Account> findByUserId(Long userId);

    boolean existsByUserIdAndAccountType(
            Long userId,
            AccountType accountType
    );

    Optional<Account> findByUserIdAndAccountType(
            Long userId,
            AccountType accountType
    );

    Optional<Account> findByIdAndUserId(
            Long accountId,
            Long userId
    );
}