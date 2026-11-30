package ma.majrisalma.order_service.commands;

import lombok.Builder;
import lombok.Data;
import ma.majrisalma.order_service.dtos.OrderLineData;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDate;
import java.util.List;

@Data @Builder
public class CreateOrderCommand {
    @TargetAggregateIdentifier
    private String id;
    private String customerId;
    private LocalDate deliveryDate;
    private String deliveryAddress;
    private List<OrderLineData> lines;
}