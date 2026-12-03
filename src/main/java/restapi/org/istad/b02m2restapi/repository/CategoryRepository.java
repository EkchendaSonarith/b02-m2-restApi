package restapi.org.istad.b02m2restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import restapi.org.istad.b02m2restapi.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}