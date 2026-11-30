package ma.majrisalma.inventory_service.projections;

import lombok.RequiredArgsConstructor;
import ma.majrisalma.inventory_service.entities.Category;
import ma.majrisalma.inventory_service.entities.Product;
import ma.majrisalma.inventory_service.events.CategoryCreatedEvent;
import ma.majrisalma.inventory_service.events.ProductCreatedEvent;
import ma.majrisalma.inventory_service.events.ProductQuantityUpdatedEvent;
import ma.majrisalma.inventory_service.queries.GetAllCategoriesQuery;
import ma.majrisalma.inventory_service.queries.GetAllProductsQuery;
import ma.majrisalma.inventory_service.queries.GetProductByIdQuery;
import ma.majrisalma.inventory_service.repositories.CategoryRepository;
import ma.majrisalma.inventory_service.repositories.ProductRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class InventoryProjection {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    // ===== Event handlers : mettent à jour la base de lecture =====

    @EventHandler
    public void on(CategoryCreatedEvent event) {
        categoryRepository.save(new Category(event.getId(), event.getName(), event.getDescription()));
    }

    @EventHandler
    public void on(ProductCreatedEvent event) {
        Category category = categoryRepository.findById(event.getCategoryId()).orElse(null);
        productRepository.save(Product.builder()
                .id(event.getId())
                .name(event.getName())
                .price(event.getPrice())
                .quantity(event.getQuantity())
                .state(event.getState())
                .category(category)
                .build());
    }

    @EventHandler
    public void on(ProductQuantityUpdatedEvent event) {
        productRepository.findById(event.getId()).ifPresent(product -> {
            product.setQuantity(event.getQuantity());
            product.setState(event.getState());
            productRepository.save(product);
        });
    }

    // ===== Query handlers : répondent aux requêtes de lecture =====

    @QueryHandler
    public List<Product> handle(GetAllProductsQuery query) {
        return productRepository.findAll();
    }

    @QueryHandler
    public Product handle(GetProductByIdQuery query) {
        return productRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Produit introuvable : " + query.getId()));
    }

    @QueryHandler
    public List<Category> handle(GetAllCategoriesQuery query) {
        return categoryRepository.findAll();
    }
}