package restapi.org.istad.b02m2restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import restapi.org.istad.b02m2restapi.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
