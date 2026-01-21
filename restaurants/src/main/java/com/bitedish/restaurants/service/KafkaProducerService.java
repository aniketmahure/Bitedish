package com.bitedish.restaurants.service;

import com.bitedish.restaurants.entity.RestaurantEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;

@Slf4j
@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    // With callback
    public void sendMessageWithCallback(String topic, RestaurantEntity restaurantEntity) {
        CompletableFuture<SendResult<String, String>> future =
                kafkaTemplate.send(topic, restaurantEntity.getName());

        future.whenComplete((result, ex) -> {
            if (ex == null) {
                log.info("Sent message=[" + restaurantEntity.getName() +
                        "] with offset=[" + result.getRecordMetadata().offset() + "]");
            } else {
                log.info("Unable to send message=[" +
                        restaurantEntity.getName() + "] due to : " + ex.getMessage());
            }
        });
    }
}
