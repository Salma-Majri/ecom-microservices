package ma.majrisalma.order_service.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.majrisalma.order_service.events.OrderCreatedEvent;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderKafkaPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @EventHandler
    public void on(OrderCreatedEvent event) throws Exception {
        double total = event.getLines().stream()
                .mapToDouble(l -> l.getQuantity() * l.getUnitPrice() * (1 - l.getDiscount() / 100))
                .sum();

        String message = objectMapper.writeValueAsString(Map.of(
                "orderId", event.getId(),
                "customerId", event.getCustomerId(),
                "total", total,
                "timestamp", System.currentTimeMillis()));

        kafkaTemplate.send("orders", event.getId(), message);
        log.info("Commande publiée dans Kafka : {}", message);
    }
}