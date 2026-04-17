package com.alex.usersapi.service;

import com.alex.usersapi.dto.CreateUserDTO;
import com.alex.usersapi.dto.UpdateUserDTO;
import com.alex.usersapi.dto.UserResponseDTO;
import com.alex.usersapi.exception.UserNotFoundException;
import com.alex.usersapi.model.User;
import com.alex.usersapi.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<UserResponseDTO> getAllUsers() {
        return repository.findAll()
                .stream()
                .map(u -> new UserResponseDTO(u.getId(), u.getPrenom(), u.getAge()))
                .toList();
    }

    public Optional<UserResponseDTO> getUserById(Long id) {
        return repository.findById(id)
                .map(u -> new UserResponseDTO(u.getId(), u.getPrenom(), u.getAge()));
    }

    public UserResponseDTO createUser(CreateUserDTO dto) {
        User user = new User();
        user.setPrenom(dto.getPrenom());
        user.setAge(dto.getAge());
        User saved = repository.save(user);
        return new UserResponseDTO(saved.getId(), saved.getPrenom(), saved.getAge());
    }

    public Optional<UserResponseDTO> updateUser(Long id, UpdateUserDTO dto) {
        return repository.findById(id)
                .map(user -> {
                    user.setPrenom(dto.getPrenom());
                    user.setAge(dto.getAge());
                    User saved = repository.save(user);
                    return new UserResponseDTO(saved.getId(), saved.getPrenom(), saved.getAge());
                });
    }

    public void deleteUser(Long id) {
        if (!repository.existsById(id)) {
            throw new UserNotFoundException(id);
        }
        repository.deleteById(id);
    }
}