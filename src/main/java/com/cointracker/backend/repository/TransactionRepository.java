package com.cointracker.backend.repository;

import com.cointracker.backend.model.Transaction;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
  List<Transaction> findAllByWalletAddress(String walletAddress);

  Transaction findByHash(String hash);
}
