package com.lafundae.demo.service;

import com.lafundae.demo.model.User;
import com.lafundae.demo.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Mock
    private UserRepository userRepository; // mock de la BD

    @InjectMocks
    private UserService userService; // servicio real que usamos

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // inicializa @Mock y @InjectMocks
    }

    @Test
    void testCreateUser() {
        User mockUser = new User("Daniel", "daniel@example.com");

        when(userRepository.save(any(User.class))).thenReturn(mockUser);

        User created = userService.createUser("Daniel", "daniel@example.com");

        assertNotNull(created);
        assertEquals("Daniel", created.getName());
        verify(userRepository, times(1)).save(any(User.class)); // verifica que save se llamó
    }

    @Test
    void testGetUserById() {
        User mockUser = new User("Daniel", "daniel@example.com");

        when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));

        Optional<User> fetched = userService.getUserById(1L);

        assertTrue(fetched.isPresent());
        assertEquals("Daniel", fetched.get().getName());
        verify(userRepository, times(1)).findById(1L); // verifica que findById se llamó
    }

    @Test
    void testUpdateUser() {
        User mockUser = new User("Old", "old@example.com");
        when(userRepository.findById(1L)).thenReturn(Optional.of(mockUser));
        when(userRepository.save(any(User.class))).thenReturn(mockUser);

        Optional<User> updated = userService.updateUser(1L, "New", "new@example.com");

        assertTrue(updated.isPresent());
        assertEquals("New", updated.get().getName());
        verify(userRepository, times(1)).save(mockUser);
    }

    @Test
    void testDeleteUser() {
        when(userRepository.existsById(1L)).thenReturn(true);
        doNothing().when(userRepository).deleteById(1L);

        boolean result = userService.deleteUser(1L);

        assertTrue(result);
        verify(userRepository, times(1)).deleteById(1L);
    }
}
