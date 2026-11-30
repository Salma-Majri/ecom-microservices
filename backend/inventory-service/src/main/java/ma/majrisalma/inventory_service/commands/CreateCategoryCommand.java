package ma.majrisalma.inventory_service.commands;

import lombok.Builder;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data @Builder
public class CreateCategoryCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private String description;
}