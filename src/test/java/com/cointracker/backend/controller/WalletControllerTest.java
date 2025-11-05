package com.cointracker.backend.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.cointracker.backend.dto.WalletRequest;
import com.cointracker.backend.dto.WalletResponse;
import com.cointracker.backend.service.WalletService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(WalletController.class)
class WalletControllerTest {

  @Autowired private MockMvc mockMvc;

  @MockitoBean private WalletService walletService;

  @Test
  void shouldReturnWalletList() throws Exception {
    WalletResponse wallet = new WalletResponse();
    wallet.setId(UUID.randomUUID());
    wallet.setAddress("0xABC");
    wallet.setBalance(100L);

    Mockito.when(walletService.findAll(50, 0)).thenReturn(List.of(wallet));

    mockMvc
        .perform(get("/api/v1/wallets"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].address").value("0xABC"))
        .andExpect(jsonPath("$[0].balance").value(100));
  }

  @Test
  void shouldReturnSingleWallet() throws Exception {
    WalletResponse wallet = new WalletResponse();
    wallet.setId(UUID.randomUUID());
    wallet.setAddress("0xABC");
    wallet.setBalance(200L);

    Mockito.when(walletService.getWallet("0xABC")).thenReturn(wallet);

    mockMvc
        .perform(get("/api/v1/wallets/0xABC"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.address").value("0xABC"))
        .andExpect(jsonPath("$.balance").value(200));
  }

  @Test
  void shouldCreateWallet() throws Exception {
    WalletRequest request = WalletRequest.builder().address("0xABC").build();

    WalletResponse response = new WalletResponse();
    response.setId(UUID.randomUUID());
    response.setAddress("0xABC");
    response.setBalance(0L);
    ObjectMapper objectMapper = new ObjectMapper();

    Mockito.when(walletService.createWallet(Mockito.any())).thenReturn(response);

    mockMvc
        .perform(
            post("/api/v1/wallets")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.address").value("0xABC"))
        .andExpect(jsonPath("$.balance").value(0));
  }

  @Test
  void shouldDeleteWallet() throws Exception {
    mockMvc.perform(delete("/api/v1/wallets/0xABC")).andExpect(status().isNoContent());
  }
}
