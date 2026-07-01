package com.example.demo.repository;

import com.example.demo.model.entity.UserEntity;

import java.util.Optional;

public interface UserRepository {

    Optional<UserEntity> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByName(String name);

    void save(UserEntity user);
}