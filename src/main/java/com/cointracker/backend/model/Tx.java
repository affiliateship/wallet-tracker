package com.cointracker.backend.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

@Getter
public class Tx {
  @JsonProperty("hash")
  private String hash;

  @JsonProperty("fee")
  private int fee;
}
