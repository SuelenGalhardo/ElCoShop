package com.elcoshop.app.kafka;

import org.springframework.boot.CommandLineRunner;
import org.springframework.kafka.config.KafkaListenerEndpointRegistry;
import org.springframework.kafka.listener.MessageListenerContainer;
import org.springframework.stereotype.Component;

@Component
public class KafkaDemoRunner implements CommandLineRunner {

    private final Producer producer;
    private final KafkaListenerEndpointRegistry registry;

    public KafkaDemoRunner(Producer producer, KafkaListenerEndpointRegistry registry) {
        this.producer = producer;
        this.registry = registry;
    }

    @Override
    public void run(String... args) {
        this.producer.sendMessage("key", "value");
        MessageListenerContainer listenerContainer = registry.getListenerContainer("myConsumer");
        if (listenerContainer != null) {
            listenerContainer.start();
        }
    }
}
