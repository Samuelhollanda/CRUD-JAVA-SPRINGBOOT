package com.samuel.cadastro_usuario.infrastructure.repository;

import com.samuel.cadastro_usuario.infrastructure.entitys.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> getUserByEmail(String email);

    @Transactional
    void deleteUserByEmail(String email);
}
