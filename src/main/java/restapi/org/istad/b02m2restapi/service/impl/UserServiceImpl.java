package restapi.org.istad.b02m2restapi.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import restapi.org.istad.b02m2restapi.model.User;
import restapi.org.istad.b02m2restapi.repository.UserRepository;
import restapi.org.istad.b02m2restapi.service.UserService;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<User> getAll() {
        return userRepository.selectAll();
    }

    @Override
    public User getById(UUID id) {
        return userRepository.selectById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    @Override
    public User create(User user) {
        // Generate a new UUID
        user.setId(UUID.randomUUID());
        user.setIsActive(true);
        userRepository.insert(user);
        return user;
    }

    @Override
    public void delete(UUID id) {
        boolean removed = userRepository.delete(id);
        if (!removed) {
            throw new RuntimeException("User not found or could not be deleted with id: " + id);
        }
    }
}