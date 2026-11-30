package ma.majrisalma.customer_service.controllers;

import lombok.RequiredArgsConstructor;
import ma.majrisalma.customer_service.entities.Customer;
import ma.majrisalma.customer_service.queries.GetAllCustomersQuery;
import ma.majrisalma.customer_service.queries.GetCustomerByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/customers")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CustomerQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<Customer>> getAllCustomers() {
        return queryGateway.query(new GetAllCustomersQuery(), ResponseTypes.multipleInstancesOf(Customer.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<Customer> getCustomerById(@PathVariable String id) {
        return queryGateway.query(new GetCustomerByIdQuery(id), ResponseTypes.instanceOf(Customer.class));
    }
}