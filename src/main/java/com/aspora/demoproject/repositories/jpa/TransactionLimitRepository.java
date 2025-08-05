package com.aspora.demoproject.repositories.jpa;

import com.aspora.demoproject.entities.TransactionLimit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionLimitRepository extends JpaRepository<TransactionLimit, Long> {
  // Add custom query methods if needed
}
