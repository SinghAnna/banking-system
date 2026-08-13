package edu.anant.repository;

import edu.anant.entity.Nominee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface NomineeRepository
        extends JpaRepository<Nominee, Long> {

    List<Nominee> findByAccountUserId(
            Long userId
    );

    Optional<Nominee> findByIdAndAccountUserId(
            Long id,
            Long userId
    );

    boolean existsByAccountIdAndPrimaryNomineeTrue(
            Long accountId
    );
    Optional<Nominee> findByAccountIdAndPrimaryNomineeTrue(
            Long accountId
    );
}