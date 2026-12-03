package restapi.org.istad.b02m2restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import restapi.org.istad.b02m2restapi.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {}