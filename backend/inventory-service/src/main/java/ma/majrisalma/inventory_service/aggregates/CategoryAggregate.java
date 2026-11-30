package ma.majrisalma.inventory_service.aggregates;

import lombok.NoArgsConstructor;
import ma.majrisalma.inventory_service.commands.CreateCategoryCommand;
import ma.majrisalma.inventory_service.events.CategoryCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor
public class CategoryAggregate {

    @AggregateIdentifier
    private String id;
    private String name;
    private String description;

    @CommandHandler
    public CategoryAggregate(CreateCategoryCommand command) {
        if (command.getName() == null || command.getName().isBlank())
            throw new IllegalArgumentException("Le nom de la catégorie est obligatoire");

        AggregateLifecycle.apply(new CategoryCreatedEvent(
                command.getId(), command.getName(), command.getDescription()));
    }

    @EventSourcingHandler
    public void on(CategoryCreatedEvent event) {
        this.id = event.getId();
        this.name = event.getName();
        this.description = event.getDescription();
    }
}