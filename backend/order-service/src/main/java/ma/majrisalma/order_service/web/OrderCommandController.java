package ma.majrisalma.order_service.web;

import lombok.RequiredArgsConstructor;
import ma.majrisalma.order_service.commands.ChangeOrderStatusCommand;
import ma.majrisalma.order_service.commands.CreateOrderCommand;
import ma.majrisalma.order_service.dtos.OrderLineData;
import ma.majrisalma.order_service.enums.OrderStatus;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/orders")
@RequiredArgsConstructor
@CrossOrigin("*")
public class OrderCommandController {

    private final CommandGateway commandGateway;

    @PostMapping
    public CompletableFuture<String> createOrder(@RequestBody OrderRequest request) {
        return commandGateway.send(CreateOrderCommand.builder()
                .id(UUID.randomUUID().toString())
                .customerId(request.customerId())
                .deliveryDate(request.deliveryDate())
                .deliveryAddress(request.deliveryAddress())
                .lines(request.lines())
                .build());
    }

    @PutMapping("/{id}/status")
    public CompletableFuture<Object> changeStatus(@PathVariable String id, @RequestParam OrderStatus status) {
        return commandGateway.send(new ChangeOrderStatusCommand(id, status));
    }

    public record OrderRequest(String customerId, LocalDate deliveryDate,
                               String deliveryAddress, List<OrderLineData> lines) {}
}