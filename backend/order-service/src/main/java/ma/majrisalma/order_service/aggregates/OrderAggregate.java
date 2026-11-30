package ma.majrisalma.order_service.aggregates;

import lombok.NoArgsConstructor;
import ma.majrisalma.order_service.commands.ChangeOrderStatusCommand;
import ma.majrisalma.order_service.commands.CreateOrderCommand;
import ma.majrisalma.order_service.dtos.OrderLineData;
import ma.majrisalma.order_service.enums.OrderStatus;
import ma.majrisalma.order_service.events.OrderCreatedEvent;
import ma.majrisalma.order_service.events.OrderStatusChangedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Aggregate
@NoArgsConstructor
public class OrderAggregate {

    @AggregateIdentifier
    private String id;
    private String customerId;
    private OrderStatus status;
    private List<OrderLineData> lines;

    @CommandHandler
    public OrderAggregate(CreateOrderCommand command) {
        if (command.getCustomerId() == null || command.getCustomerId().isBlank())
            throw new IllegalArgumentException("Le client est obligatoire");
        if (command.getLines() == null || command.getLines().isEmpty())
            throw new IllegalArgumentException("La commande doit contenir au moins une ligne");
        for (OrderLineData line : command.getLines()) {
            if (line.getQuantity() <= 0)
                throw new IllegalArgumentException("Quantité invalide pour le produit " + line.getProductId());
            if (line.getDiscount() < 0 || line.getDiscount() > 100)
                throw new IllegalArgumentException("Remise invalide (0 à 100 %)");
        }

        AggregateLifecycle.apply(new OrderCreatedEvent(
                command.getId(),
                command.getCustomerId(),
                LocalDate.now(),
                command.getDeliveryDate(),
                command.getDeliveryAddress(),
                OrderStatus.CREATED,
                command.getLines()));
    }

    @CommandHandler
    public void handle(ChangeOrderStatusCommand command) {
        if (!allowedTransitions(this.status).contains(command.getStatus()))
            throw new IllegalStateException(
                    "Transition interdite : " + this.status + " -> " + command.getStatus());

        AggregateLifecycle.apply(new OrderStatusChangedEvent(command.getId(), command.getStatus()));
    }

    // Cycle de vie d'une commande
    private Set<OrderStatus> allowedTransitions(OrderStatus current) {
        return switch (current) {
            case CREATED -> Set.of(OrderStatus.ACTIVATED, OrderStatus.CANCELLED);
            case ACTIVATED -> Set.of(OrderStatus.IN_PREPARATION, OrderStatus.CANCELLED);
            case IN_PREPARATION -> Set.of(OrderStatus.SHIPPED, OrderStatus.CANCELLED);
            case SHIPPED -> Set.of(OrderStatus.DELIVERED);
            case DELIVERED, CANCELLED -> Set.of();
        };
    }

    @EventSourcingHandler
    public void on(OrderCreatedEvent event) {
        this.id = event.getId();
        this.customerId = event.getCustomerId();
        this.status = event.getStatus();
        this.lines = event.getLines();
    }

    @EventSourcingHandler
    public void on(OrderStatusChangedEvent event) {
        this.status = event.getStatus();
    }
}