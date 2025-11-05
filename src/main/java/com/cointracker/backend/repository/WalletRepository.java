package com.cointracker.backend.repository;

import com.cointracker.backend.model.Wallet;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface WalletRepository extends JpaRepository<Wallet, UUID> {
  @Transactional
  void deleteByAddress(String address);

  Wallet findByAddress(String address);

  List<Wallet> findAllBySyncStatus(String syncStatus);
}
