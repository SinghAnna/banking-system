package edu.anant.repository;

import edu.anant.entity.Kyc;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface KycRepository extends JpaRepository<Kyc, Long> {

    Optional<Kyc> findByPanNumber(String panNumber);

    Optional<Kyc> findByAadhaarNumber(String aadhaarNumber);

    Optional<Kyc> findByUserId(Long userId);
}