package com.micael.demo.service;

import com.micael.demo.entity.User;
import com.micael.demo.dto.CreateUserDTO;
import com.micael.demo.dto.UpdateUserDTO;
import com.micael.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 1. CRIAÇÃO (C)
    public User createUser(CreateUserDTO dto) {
        User newUser = new User();
        newUser.setUsername(dto.username());
        newUser.setEmail(dto.email());
        newUser.setPassword(dto.password());
        newUser.setCreatedAt(Instant.now());
        newUser.setUpdatedAt(Instant.now());

        return userRepository.save(newUser);
    }

    // 2. LISTAGEM GERAL (R)
    public List<User> listAllUsers() {
        return userRepository.findAll();
    }

    // 3. BUSCA POR ID (R)
    public Optional<User> getUserById(UUID id) {
        return userRepository.findById(id);
    }

    // 4. EDIÇÃO (U)
    public Optional<User> updateUser(UUID id, UpdateUserDTO dto) {
        Optional<User> existingUser = userRepository.findById(id);

        if (existingUser.isPresent()) {
            User userToUpdate = existingUser.get();

            // Lógica de atualização
            if (dto.username() != null) {
                userToUpdate.setUsername(dto.username());
            }
            if (dto.password() != null) {
                userToUpdate.setPassword(dto.password());
            }
            userToUpdate.setUpdatedAt(Instant.now());

            return Optional.of(userRepository.save(userToUpdate));
        }

        return Optional.empty();
    }

    // 5. EXCLUSÃO (D)
    public void deleteUser(UUID id) {
        userRepository.deleteById(id);
    }
}