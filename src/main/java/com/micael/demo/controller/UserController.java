package com.micael.demo.controller;

import com.micael.demo.dto.CreateUserDTO;
import com.micael.demo.dto.UpdateUserDTO;
import com.micael.demo.entity.User;
import com.micael.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/v1/users")
public class UserController {

    @Autowired
    private UserService userService;

    // 1. CRIAÇÃO (POST) -> URL: /v1/users
    @PostMapping
    public ResponseEntity<Void> create(@RequestBody CreateUserDTO dto) {
        User createdUser = userService.createUser(dto);

        // Retorna a URL do novo recurso (Status 201 CREATED)
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdUser.getId())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    // 2. LISTAGEM GERAL (GET) -> URL: /v1/users
    @GetMapping
    public ResponseEntity<List<User>> list() {
        List<User> users = userService.listAllUsers();
        return ResponseEntity.ok(users); // Status 200 OK
    }

    // 3. BUSCA POR ID (GET) -> URL: /v1/users/{id}
    @GetMapping("/{id}")
    public ResponseEntity<User> findById(@PathVariable("id") UUID id) {
        Optional<User> user = userService.getUserById(id);

        // Retorna 200 OK ou 404 NOT FOUND
        return user.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 4. EDIÇÃO (PUT) -> URL: /v1/users/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Void> update(@PathVariable("id") UUID id, @RequestBody UpdateUserDTO dto) {
        Optional<User> updatedUser = userService.updateUser(id, dto);

        // Retorna 204 NO CONTENT se atualizado, ou 404 NOT FOUND
        return updatedUser.map(u -> ResponseEntity.noContent().<Void>build())
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 5. EXCLUSÃO (DELETE) -> URL: /v1/users/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") UUID id) {
        userService.deleteUser(id);

        return ResponseEntity.noContent().build(); // Status 204 NO CONTENT
    }
}