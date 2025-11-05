package com.cointracker.backend.kafka;

import com.cointracker.backend.kafka.event.WalletEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class WalletProducer {

  @Autowired private KafkaTemplate<String, String> kafkaTemplate;

  @Value("${kafka.topic}")
  private String topic;

  public void publish(WalletEvent event) {
    try {
      ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
      String json = ow.writeValueAsString(event);
      kafkaTemplate.send(topic, event.getAddress(), json);
      log.info("Event published successfully: {}", event.getAddress());
    } catch (Exception e) {
      log.error("Error while publishing event with address: {}", event.getAddress(), e);
    }
  }
}
