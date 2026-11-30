package ma.majrisalma.order_service.web;

import lombok.RequiredArgsConstructor;
import ma.majrisalma.order_service.dtos.OrderResponse;
import ma.majrisalma.order_service.queries.GetAllOrdersQuery;
import ma.majrisalma.order_service.queries.GetOrderByIdQuery;
import ma.majrisalma.order_service.queries.GetOrdersByCustomerQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries/orders")
@RequiredArgsConstructor
@CrossOrigin("*")
public class OrderQueryController {

    private final QueryGateway queryGateway;

    @GetMapping
    public CompletableFuture<List<OrderResponse>> getAll() {
        return queryGateway.query(new GetAllOrdersQuery(), ResponseTypes.multipleInstancesOf(OrderResponse.class));
    }

    @GetMapping("/{id}")
    public CompletableFuture<OrderResponse> getById(@PathVariable String id) {
        return queryGateway.query(new GetOrderByIdQuery(id), ResponseTypes.instanceOf(OrderResponse.class));
    }

    @GetMapping("/customer/{customerId}")
    public CompletableFuture<List<OrderResponse>> getByCustomer(@PathVariable String customerId) {
        return queryGateway.query(new GetOrdersByCustomerQuery(customerId),
                ResponseTypes.multipleInstancesOf(OrderResponse.class));
    }
}