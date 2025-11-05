package com.cointracker.backend.dto;

import com.cointracker.backend.model.Transaction;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class WalletResponse {
  private UUID id;
  private String address;
  private Long balance;
  private Long received;
  private Long sent;
  private Long numberOfTransactions;
  private LocalDateTime lastSync;
  private LocalDateTime createdAt;
  private List<Transaction> transactions;
}
