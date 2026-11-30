package ma.majrisalma.inventory_service.repositories;

import ma.majrisalma.inventory_service.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, String> {
}