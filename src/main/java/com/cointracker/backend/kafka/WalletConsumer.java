package com.cointracker.backend.kafka;

import com.cointracker.backend.kafka.event.WalletEvent;
import com.cointracker.backend.service.WalletService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class WalletConsumer {

  @Autowired private WalletService walletService;

  @Value("${blockchain.uri}")
  private String uri;

  @KafkaListener(topics = "${kafka.topic}", groupId = "${kafka.consumer.group-id}")
  public void listen(ConsumerRecord<String, String> record) {
    log.info("Consumed a new message from topic: {}, key: {}", record.topic(), record.key());
    walletService.syncTransactions(record.key());
  }

  private WalletEvent jsonToPojo(String value) {
    ObjectMapper mapper = new ObjectMapper();
    try {
      return mapper.readValue(value, WalletEvent.class);
    } catch (Exception e) {
      throw new RuntimeException();
    }
  }
}
