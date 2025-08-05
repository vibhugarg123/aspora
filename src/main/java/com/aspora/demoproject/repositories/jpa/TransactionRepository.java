package com.aspora.demoproject.repositories.jpa;

import com.aspora.demoproject.entities.Transaction;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
  // Add custom query methods if needed
  Optional<Transaction> findByRequestId(String requestId);
}
