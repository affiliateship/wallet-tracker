package com.cointracker.backend.service;

import com.cointracker.backend.kafka.WalletProducer;
import com.cointracker.backend.kafka.event.WalletEvent;
import com.cointracker.backend.model.Wallet;
import com.cointracker.backend.repository.WalletRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class WalletSchedulerService {

  @Autowired WalletRepository walletRepository;

  @Autowired private WalletProducer walletProducer;

  //@Scheduled(fixedDelay = 60000, initialDelay = 10000)
  public void sync() {
    log.info("Syncing wallets at time: " + LocalDateTime.now());
    List<Wallet> walletList = walletRepository.findAllBySyncStatus("READY");
    for (Wallet wallet : walletList) {
      WalletEvent walletEvent =
          WalletEvent.builder().id(wallet.getId()).address(wallet.getAddress()).build();
      walletProducer.publish(walletEvent);
      wallet.setSyncStatus("SYNCING");
      walletRepository.save(wallet);
    }
  }
}
