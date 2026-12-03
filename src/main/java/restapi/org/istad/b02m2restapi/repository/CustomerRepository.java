package restapi.org.istad.b02m2restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import restapi.org.istad.b02m2restapi.model.Customer;

import java.util.UUID;

public interface CustomerRepository
        extends JpaRepository<Customer, UUID> {
}
