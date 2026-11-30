package ma.majrisalma.customer_service.aggregates;

import ma.majrisalma.customer_service.commands.CreateCustomerCommand;
import ma.majrisalma.customer_service.events.CustomerCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;

import static org.axonframework.modelling.command.AggregateLifecycle.apply;

@Aggregate
public class CustomerAggregate {

    @AggregateIdentifier
    private String id;
    private String name;
    private String address;
    private String email;
    private String phone;

    public CustomerAggregate() {
        // Requis par Axon Framework
    }

    @CommandHandler
    public CustomerAggregate(CreateCustomerCommand command) {
        // Règles de validation métier si nécessaire
        if (command.getName() == null || command.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom du client ne peut pas être vide.");
        }

        // Émission de l'événement
        apply(new CustomerCreatedEvent(
                command.getId(),
                command.getName(),
                command.getAddress(),
                command.getEmail(),
                command.getPhone()
        ));
    }

    @EventSourcingHandler
    public void on(CustomerCreatedEvent event) {
        this.id = event.getId();
        this.name = event.getName();
        this.address = event.getAddress();
        this.email = event.getEmail();
        this.phone = event.getPhone();
    }
}