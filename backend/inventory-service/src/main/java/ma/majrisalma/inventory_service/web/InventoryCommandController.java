package ma.majrisalma.inventory_service.web;

import lombok.RequiredArgsConstructor;
import ma.majrisalma.inventory_service.commands.CreateCategoryCommand;
import ma.majrisalma.inventory_service.commands.CreateProductCommand;
import ma.majrisalma.inventory_service.commands.UpdateProductQuantityCommand;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands")
@RequiredArgsConstructor
@CrossOrigin("*")
public class InventoryCommandController {

    private final CommandGateway commandGateway;

    @PostMapping("/categories")
    public CompletableFuture<String> createCategory(@RequestBody CategoryRequest request) {
        return commandGateway.send(CreateCategoryCommand.builder()
                .id(UUID.randomUUID().toString())
                .name(request.name())
                .description(request.description())
                .build());
    }

    @PostMapping("/products")
    public CompletableFuture<String> createProduct(@RequestBody ProductRequest request) {
        return commandGateway.send(CreateProductCommand.builder()
                .id(UUID.randomUUID().toString())
                .name(request.name())
                .price(request.price())
                .quantity(request.quantity())
                .categoryId(request.categoryId())
                .build());
    }

    @PutMapping("/products/{id}/quantity")
    public CompletableFuture<Object> updateQuantity(@PathVariable String id, @RequestParam int quantity) {
        return commandGateway.send(new UpdateProductQuantityCommand(id, quantity));
    }

    public record CategoryRequest(String name, String description) {}
    public record ProductRequest(String name, double price, int quantity, String categoryId) {}
}