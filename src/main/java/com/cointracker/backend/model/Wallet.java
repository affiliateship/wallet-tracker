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
@Table(name = "wallet")
@Builder
public class Wallet {
  @Id private UUID id;

  @Column(unique = true, nullable = false)
  private String address;

  @Column() private Long balance;

  @Column() private Long received;

  @Column() private Long sent;

  @Column() private Long numberOfTransactions;

  @Column() private String syncStatus;

  @Column() private LocalDateTime lastSync;

  @Column(name = "created_at", nullable = false)
  private LocalDateTime createdAt;
}
