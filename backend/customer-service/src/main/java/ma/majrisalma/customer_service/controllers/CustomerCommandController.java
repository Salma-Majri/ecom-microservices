package ma.majrisalma.customer_service.controllers;

import lombok.RequiredArgsConstructor;
import ma.majrisalma.customer_service.commands.CreateCustomerCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands/customers")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CustomerCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/create")
    public CompletableFuture<String> createCustomer(@RequestBody CustomerRequestDTO request) {
        return commandGateway.send(CreateCustomerCommand.builder()
                .id(UUID.randomUUID().toString())
                .name(request.name())
                .address(request.address())
                .email(request.email())
                .phone(request.phone())
                .build());
    }

    public record CustomerRequestDTO(String name, String address, String email, String phone) {}
}