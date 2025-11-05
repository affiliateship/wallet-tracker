package com.cointracker.backend.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Balance {
  @JsonProperty("address")
  private String address;

  @JsonProperty("n_tx")
  private long numberOfTransactions;

  @JsonProperty("total_received")
  private long totalReceived;

  @JsonProperty("total_sent")
  private long totalSent;

  @JsonProperty("final_balance")
  private long finalBalance;

  @JsonProperty("txs")
  private List<Tx> txs;
}
