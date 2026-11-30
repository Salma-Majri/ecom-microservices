package ma.majrisalma.inventory_service.web;

import ma.majrisalma.inventory_service.entities.Product;
import ma.majrisalma.inventory_service.repositories.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/products")
@CrossOrigin("*")
public class ProductController {
    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @PostMapping
    public Product saveProduct(@RequestBody Product product) {
        product.setId(UUID.randomUUID().toString());
        return productRepository.save(product);
    }
}