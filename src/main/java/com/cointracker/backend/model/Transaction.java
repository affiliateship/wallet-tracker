package com.cointracker.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "transaction")
@Builder
public class Transaction {
  @Id
  @Column(name = "transaction_id", unique = true, nullable = false)
  private UUID transactionId;

  @Column(unique = true, nullable = false)
  private String hash;

  @Column private String walletAddress;

  @Column private LocalDateTime createdAt;
}
