package com.cointracker.backend.service.impl;

import com.cointracker.backend.dto.WalletRequest;
import com.cointracker.backend.dto.WalletResponse;
import com.cointracker.backend.model.Balance;
import com.cointracker.backend.model.Transaction;
import com.cointracker.backend.model.Tx;
import com.cointracker.backend.model.Wallet;
import com.cointracker.backend.repository.TransactionRepository;
import com.cointracker.backend.repository.WalletRepository;
import com.cointracker.backend.service.WalletService;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@Slf4j
public class WalletServiceImpl implements WalletService {

  @Autowired private WalletRepository walletRepository;

  @Autowired private TransactionRepository transactionRepository;

  @Autowired RestTemplate restTemplate;

  @Value("${blockchain.uri}")
  private String uri;

  @Override
  public WalletResponse getWallet(String address) {
    Wallet wallet = walletRepository.findByAddress(address);
    List<Transaction> transactionList = transactionRepository.findAllByWalletAddress(address);
    return mapWalletResponse(wallet, transactionList);
  }

  @Override
  public List<WalletResponse> findAll(int limit, int offset) {
    int pageNumber = offset / limit;
    Pageable pageable = PageRequest.of(pageNumber, limit);
    Page<Wallet> walletList = walletRepository.findAll(pageable);
    List<WalletResponse> walletResponseList = new ArrayList<>();
    for (Wallet wallet : walletList) {
      walletResponseList.add(mapWalletResponse(wallet, null));
    }
    return walletResponseList;
  }

  @Override
  public WalletResponse createWallet(WalletRequest request) {
    Wallet address =
        Wallet.builder()
            .id(UUID.randomUUID())
            .address(request.getAddress())
            .createdAt(LocalDateTime.now())
            .syncStatus("READY")
            .build();
    Wallet result = walletRepository.save(address);
    return mapWalletResponse(result, null);
  }

  @Override
  public void deleteWallet(String address) {
    walletRepository.deleteByAddress(address);
  }

  private WalletResponse mapWalletResponse(Wallet wallet, List<Transaction> transactionList) {
    return WalletResponse.builder()
        .id(wallet.getId())
        .address(wallet.getAddress())
        .balance(wallet.getBalance())
        .received(wallet.getReceived())
        .sent(wallet.getSent())
        .numberOfTransactions(wallet.getNumberOfTransactions())
        .lastSync(wallet.getLastSync())
        .createdAt(wallet.getCreatedAt())
        .transactions(transactionList)
        .build();
  }

  public void syncTransactions(String address) {
    String url = uri + address + "?limit=10";
    Balance balance = getBalance(url);
    Wallet wallet = walletRepository.findByAddress(address);
    wallet.setBalance(balance.getFinalBalance());
    wallet.setReceived(balance.getTotalReceived());
    wallet.setSent(balance.getTotalSent());
    wallet.setNumberOfTransactions(balance.getNumberOfTransactions());
    wallet.setLastSync(LocalDateTime.now());
    wallet.setSyncStatus("READY");
    walletRepository.save(wallet);
    saveTransactions(balance);
  }

  public void saveTransactions(Balance balance) {
    List<Tx> txList = balance.getTxs();
    List<Transaction> transactionList = new ArrayList<>();
    for (Tx tx : txList) {
      Transaction persisted = transactionRepository.findByHash(tx.getHash());
      if (persisted == null) {
        Transaction transaction =
            Transaction.builder()
                .transactionId(UUID.randomUUID())
                .hash(tx.getHash())
                .walletAddress(balance.getAddress())
                .createdAt(LocalDateTime.now())
                .build();
        transactionList.add(transaction);
      }
    }
    transactionRepository.saveAll(transactionList);
  }

  @Retryable(retryFor = Exception.class, backoff = @Backoff(random = true))
  public Balance getBalance(String url) {
    return restTemplate.getForObject(url, Balance.class);
  }
}
