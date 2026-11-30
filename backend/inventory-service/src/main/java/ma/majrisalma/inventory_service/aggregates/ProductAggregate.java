package ma.majrisalma.inventory_service.aggregates;

import lombok.NoArgsConstructor;
import ma.majrisalma.inventory_service.commands.CreateProductCommand;
import ma.majrisalma.inventory_service.commands.UpdateProductQuantityCommand;
import ma.majrisalma.inventory_service.enums.ProductState;
import ma.majrisalma.inventory_service.events.ProductCreatedEvent;
import ma.majrisalma.inventory_service.events.ProductQuantityUpdatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@NoArgsConstructor
public class ProductAggregate {

    @AggregateIdentifier
    private String id;
    private String name;
    private double price;
    private int quantity;
    private ProductState state;
    private String categoryId;

    @CommandHandler
    public ProductAggregate(CreateProductCommand command) {
        if (command.getPrice() <= 0)
            throw new IllegalArgumentException("Le prix doit être positif");
        if (command.getQuantity() < 0)
            throw new IllegalArgumentException("La quantité ne peut pas être négative");

        ProductState state = command.getQuantity() == 0 ? ProductState.RUPTURE : ProductState.DISPONIBLE;

        AggregateLifecycle.apply(new ProductCreatedEvent(
                command.getId(), command.getName(), command.getPrice(),
                command.getQuantity(), state, command.getCategoryId()));
    }

    @CommandHandler
    public void handle(UpdateProductQuantityCommand command) {
        if (command.getQuantity() < 0)
            throw new IllegalArgumentException("La quantité ne peut pas être négative");
        if (this.state == ProductState.ABANDON)
            throw new IllegalStateException("Produit abandonné : modification impossible");

        ProductState newState = command.getQuantity() == 0 ? ProductState.RUPTURE : ProductState.DISPONIBLE;

        AggregateLifecycle.apply(new ProductQuantityUpdatedEvent(
                command.getId(), command.getQuantity(), newState));
    }

    @EventSourcingHandler
    public void on(ProductCreatedEvent event) {
        this.id = event.getId();
        this.name = event.getName();
        this.price = event.getPrice();
        this.quantity = event.getQuantity();
        this.state = event.getState();
        this.categoryId = event.getCategoryId();
    }

    @EventSourcingHandler
    public void on(ProductQuantityUpdatedEvent event) {
        this.quantity = event.getQuantity();
        this.state = event.getState();
    }
}