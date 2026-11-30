package ma.majrisalma.order_service.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import ma.majrisalma.order_service.enums.OrderStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data @AllArgsConstructor
public class ChangeOrderStatusCommand {
    @TargetAggregateIdentifier
    private String id;
    private OrderStatus status;
}