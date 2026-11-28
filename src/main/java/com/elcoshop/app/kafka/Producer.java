package com.elcoshop.app.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class Producer {

    public static final String TOPIC = "INVOICE_KO";

    private final Logger logger = LoggerFactory.getLogger(Producer.class);
    private final KafkaTemplate<String, String> kafkaTemplate;

    public Producer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String key, String value) {
        logger.info(String.format("Producing message -> topic %s: key = %-10s value = %s", TOPIC, key, value));
        this.kafkaTemplate.send(TOPIC, key, value);
    }
}
