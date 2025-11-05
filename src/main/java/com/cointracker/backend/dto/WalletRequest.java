package com.cointracker.backend.dto;

import lombok.*;

@Builder
@Getter
@Setter
public class WalletRequest {
  String address;
}
