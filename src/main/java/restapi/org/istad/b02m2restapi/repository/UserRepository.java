package restapi.org.istad.b02m2restapi.repository;

import org.springframework.stereotype.Repository;
import restapi.org.istad.b02m2restapi.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UserRepository {
    private List<User> users;
    public UserRepository() {
        users = new ArrayList<>();
        User usrAdmin = new User(UUID.randomUUID(), "Adminnistrator", "Admin", "qwer", true);
        User usrEditor = new User(UUID.randomUUID(), "Editor", "Editor", "qwer", true);
        User usrCustomer = new User(UUID.randomUUID(), "Customer", "Customer", "qwer", true);
        users.add(usrAdmin);
        users.add(usrEditor);
        users.add(usrCustomer);
    }
    public List<User> selectAll() {
        return users;
    }

    public Optional<User> selectById(UUID id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }
    // add
    public void insert(User user) {
        users.add(user);
    }
    // delete
    public boolean delete(UUID id) {
        return users.removeIf(user -> user.getId().equals(id));
    }

}
