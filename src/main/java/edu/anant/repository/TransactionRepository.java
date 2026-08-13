package edu.anant.repository;//package edu.anant.repository;
//
//import edu.anant.entity.Transaction;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.util.List;
//import java.util.Optional;
//
//public interface TransactionRepository extends JpaRepository<Transaction, Long> {
//
//    List<Transaction> findBySenderAccountAccountNumber(String accountNumber);
//
//    List<Transaction> findByReceiverAccountAccountNumber(String accountNumber);
//
//    Optional<Transaction> findByReferenceNumber(String referenceNumber);
//
//    List<Transaction> findBySenderAccountUserIdOrReceiverAccountUserId(
//            Long senderUserId,
//            Long receiverUserId
//    );
//
//    // Recommended
//    List<Transaction> findBySenderAccountUserId(Long userId);
//
//    List<Transaction> findByReceiverAccountUserId(Long userId);
//
//
//}

import edu.anant.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    Optional<Transaction> findByReferenceNumber(String referenceNumber);

    Page<Transaction> findBySenderAccountUserIdOrReceiverAccountUserId(
            Long senderUserId,
            Long receiverUserId,
            Pageable pageable
    );

    Page<Transaction> findBySenderAccountUserId(
            Long userId,
            Pageable pageable
    );

    Page<Transaction> findByReceiverAccountUserId(
            Long userId,
            Pageable pageable
    );
}