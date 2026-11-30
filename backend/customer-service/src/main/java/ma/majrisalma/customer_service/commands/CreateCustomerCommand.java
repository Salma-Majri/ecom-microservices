package ma.majrisalma.customer_service.commands;

import lombok.Builder;
import lombok.Data;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Data
@Builder
public class CreateCustomerCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private String address;
    private String email;
    private String phone;
}