package ma.majrisalma.inventory_service.repositories;

import ma.majrisalma.inventory_service.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}