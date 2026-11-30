package ma.majrisalma.customer_service.repositories;

import ma.majrisalma.customer_service.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, String> {
}