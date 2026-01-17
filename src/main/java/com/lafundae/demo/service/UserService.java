package com.lafundae.demo.service;

import com.lafundae.demo.model.User;
import com.lafundae.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Servicio que gestiona usuarios.
 * 
 * @Service indica a Spring que esta clase es un componente inyectable.
 */
@Service
public class UserService {

    private final UserRepository userRepository;

    // Inyección de dependencias por constructor
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User createUser(String name, String email) {
        User user = new User(name, email);
        return userRepository.save(user);
    }

    public Optional<User> updateUser(Long id, String name, String email) {
        return userRepository.findById(id).map(u -> {
            u.setName(name);
            u.setEmail(email);
            return userRepository.save(u);
        });
    }

    public boolean deleteUser(Long id) {
        if(userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
