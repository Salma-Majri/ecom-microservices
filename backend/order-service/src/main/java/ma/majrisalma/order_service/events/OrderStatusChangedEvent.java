package ma.majrisalma.order_service.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.majrisalma.order_service.enums.OrderStatus;

@Data @NoArgsConstructor @AllArgsConstructor
public class OrderStatusChangedEvent {
    private String id;
    private OrderStatus status;
}