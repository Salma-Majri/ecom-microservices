package ma.majrisalma.order_service.repositories;

import ma.majrisalma.order_service.entities.OrderLine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderLineRepository extends JpaRepository<OrderLine, Long> {
}