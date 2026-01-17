package com.lafundae.demo.service;

import com.lafundae.demo.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Servicio que gestiona usuarios.
 * 
 * @Service indica a Spring que esta clase es un componente inyectable.
 */
@Service
public class UserService {

    private final List<User> users = new ArrayList<>();
    private Long nextId = 1L;

    /**
     * Retorna todos los usuarios
     */
    public List<User> getAllUsers() {
        return users;
    }

    /**
     * Busca un usuario por id
     */
    public Optional<User> getUserById(Long id) {
        return users.stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    /**
     * Crea un nuevo usuario
     */
    public User createUser(String name, String email) {
        User user = new User(nextId++, name, email);
        users.add(user);
        return user;
    }

    /**
     * Actualiza un usuario existente
     */
    public Optional<User> updateUser(Long id, String name, String email) {
        return getUserById(id).map(u -> {
            u.setName(name);
            u.setEmail(email);
            return u;
        });
    }

    /**
     * Elimina un usuario por id
     */
    public boolean deleteUser(Long id) {
        return users.removeIf(u -> u.getId().equals(id));
    }
}
