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
        // SELECT * FROM m2_users;
        return userRepository.findAll();
    }

    @Override
    public User getById(UUID id) {
        return userRepository.findById(id)
                .orElse(null);
    }

}