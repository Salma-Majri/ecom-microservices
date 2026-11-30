package ma.majrisalma.inventory_service.web;

import lombok.RequiredArgsConstructor;
import ma.majrisalma.inventory_service.entities.Category;
import ma.majrisalma.inventory_service.entities.Product;
import ma.majrisalma.inventory_service.queries.GetAllCategoriesQuery;
import ma.majrisalma.inventory_service.queries.GetAllProductsQuery;
import ma.majrisalma.inventory_service.queries.GetProductByIdQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/queries")
@RequiredArgsConstructor
@CrossOrigin("*")
public class InventoryQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/products")
    public CompletableFuture<List<Product>> getAllProducts() {
        return queryGateway.query(new GetAllProductsQuery(), ResponseTypes.multipleInstancesOf(Product.class));
    }

    @GetMapping("/products/{id}")
    public CompletableFuture<Product> getProduct(@PathVariable String id) {
        return queryGateway.query(new GetProductByIdQuery(id), ResponseTypes.instanceOf(Product.class));
    }

    @GetMapping("/categories")
    public CompletableFuture<List<Category>> getAllCategories() {
        return queryGateway.query(new GetAllCategoriesQuery(), ResponseTypes.multipleInstancesOf(Category.class));
    }
}