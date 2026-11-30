package ma.majrisalma.order_service.repositories;

import ma.majrisalma.order_service.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}