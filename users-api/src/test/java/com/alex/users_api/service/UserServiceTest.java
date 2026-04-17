package com.alex.users_api.service;

import com.alex.usersapi.dto.CreateUserDTO;
import com.alex.usersapi.dto.UserResponseDTO;
import com.alex.usersapi.model.User;
import com.alex.usersapi.repository.UserRepository;
import com.alex.usersapi.service.UserService;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    @Test
    void shouldCreateUser() {
        // Arrange
        UserRepository repository = Mockito.mock(UserRepository.class);
        UserService service = new UserService(repository);

        CreateUserDTO dto = new CreateUserDTO();
        dto.setPrenom("Alex");
        dto.setAge(30);

        User savedUser = new User();
        savedUser.setId(1L);
        savedUser.setPrenom("Alex");
        savedUser.setAge(30);

        Mockito.when(repository.save(Mockito.any(User.class))).thenReturn(savedUser);

        // Act
        UserResponseDTO result = service.createUser(dto);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Alex", result.getPrenom());
        assertEquals(30, result.getAge());
    }
}