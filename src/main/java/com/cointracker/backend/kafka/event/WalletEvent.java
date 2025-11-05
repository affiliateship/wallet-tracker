package com.cointracker.backend.kafka.event;

import java.util.UUID;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class WalletEvent {
  private UUID id;
  private String address;
}
