package com.cointracker.backend.service;

import com.cointracker.backend.dto.WalletRequest;
import com.cointracker.backend.dto.WalletResponse;
import java.util.List;

public interface WalletService {
  WalletResponse createWallet(WalletRequest request);

  void deleteWallet(String address);

  WalletResponse getWallet(String address);

  List<WalletResponse> findAll(int limit, int offset);

  void syncTransactions(String address);
}
