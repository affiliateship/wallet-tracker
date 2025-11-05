package com.cointracker.backend.dto;

import com.cointracker.backend.model.Tx;
import java.util.List;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class BalanceResponse {
  private String address;
  private long balance;
  private long received;
  private long sent;
  private int numberOfTransactions;
  private List<Tx> txs;
}
