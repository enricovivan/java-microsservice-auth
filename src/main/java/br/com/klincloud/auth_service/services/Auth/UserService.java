package br.com.klincloud.auth_service.services.Auth;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import br.com.klincloud.auth_service.models.UserModel;
import br.com.klincloud.auth_service.repositories.UserRepository;

@Service
public class UserService {
    
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<UserModel> findById(UUID id) {
        return userRepository.findById(id);
    }

    public Optional<UserModel> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

}
