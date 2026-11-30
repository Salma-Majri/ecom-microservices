package ma.majrisalma.customer_service.projections;

import lombok.RequiredArgsConstructor;
import ma.majrisalma.customer_service.entities.Customer;
import ma.majrisalma.customer_service.events.CustomerCreatedEvent;
import ma.majrisalma.customer_service.queries.GetAllCustomersQuery;
import ma.majrisalma.customer_service.queries.GetCustomerByIdQuery;
import ma.majrisalma.customer_service.repositories.CustomerRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CustomerProjection {

    private final CustomerRepository customerRepository;

    @EventHandler
    public void on(CustomerCreatedEvent event) {
        Customer customer = Customer.builder()
                .id(event.getId())
                .name(event.getName())
                .address(event.getAddress())
                .email(event.getEmail())
                .phone(event.getPhone())
                .build();
        customerRepository.save(customer);
    }

    @QueryHandler
    public List<Customer> handle(GetAllCustomersQuery query) {
        return customerRepository.findAll();
    }

    @QueryHandler
    public Customer handle(GetCustomerByIdQuery query) {
        return customerRepository.findById(query.getId()).orElse(null);
    }
}