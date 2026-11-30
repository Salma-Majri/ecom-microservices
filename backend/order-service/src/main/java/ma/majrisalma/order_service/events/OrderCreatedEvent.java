package ma.majrisalma.order_service.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.majrisalma.order_service.dtos.OrderLineData;
import ma.majrisalma.order_service.enums.OrderStatus;

import java.time.LocalDate;
import java.util.List;

@Data @NoArgsConstructor @AllArgsConstructor
public class OrderCreatedEvent {
    private String id;
    private String customerId;
    private LocalDate orderDate;
    private LocalDate deliveryDate;
    private String deliveryAddress;
    private OrderStatus status;
    private List<OrderLineData> lines;
}