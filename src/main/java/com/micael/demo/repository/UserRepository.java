package com.micael.demo.repository;

import com.micael.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    // O JpaRepository nos dá: save(), findAll(), findById(), deleteById(), etc.
}