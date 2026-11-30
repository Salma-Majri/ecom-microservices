package ma.majrisalma.inventory_service.commands;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data @AllArgsConstructor
public class UpdateProductQuantityCommand {
    @TargetAggregateIdentifier
    private String id;
    private int quantity;
}