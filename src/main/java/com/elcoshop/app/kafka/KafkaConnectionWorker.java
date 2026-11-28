package com.elcoshop.app.kafka;

import java.util.concurrent.TimeUnit;

import jakarta.annotation.PostConstruct;
import org.apache.kafka.clients.admin.AdminClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.config.KafkaListenerEndpointRegistry;
import org.springframework.kafka.core.KafkaAdmin;
import org.springframework.kafka.listener.MessageListenerContainer;
import org.springframework.stereotype.Component;

/**
 * Background worker that verifies the Kafka connection on startup.
 * If the broker does not respond within {@code kafka.connection.timeout-ms},
 * the connection is considered lost and the listener containers are stopped.
 */
@Component
public class KafkaConnectionWorker {

    private final Logger logger = LoggerFactory.getLogger(KafkaConnectionWorker.class);

    private final KafkaAdmin kafkaAdmin;
    private final KafkaListenerEndpointRegistry registry;

    @Value("${kafka.connection.timeout-ms:10000}")
    private long timeoutMs;

    public KafkaConnectionWorker(KafkaAdmin kafkaAdmin, KafkaListenerEndpointRegistry registry) {
        this.kafkaAdmin = kafkaAdmin;
        this.registry = registry;
    }

    @PostConstruct
    public void start() {
        Thread worker = new Thread(this::checkConnection, "kafka-connection-worker");
        worker.setDaemon(true);
        worker.start();
    }

    private void checkConnection() {
        logger.info("Verificando conexion con Kafka (timeout {} ms)...", timeoutMs);
        try (AdminClient admin = AdminClient.create(kafkaAdmin.getConfigurationProperties())) {
            admin.describeCluster().clusterId().get(timeoutMs, TimeUnit.MILLISECONDS);
            logger.info("Conexion con Kafka establecida correctamente.");
        } catch (Exception e) {
            logger.error("Conexion Kafka dada por perdida tras {} ms: {}", timeoutMs, e.getMessage());
            stopListeners();
        }
    }

    private void stopListeners() {
        for (MessageListenerContainer container : registry.getListenerContainers()) {
            if (container.isRunning()) {
                logger.warn("Deteniendo listener '{}' por conexion perdida.", container.getListenerId());
                container.stop();
            }
        }
    }
}
