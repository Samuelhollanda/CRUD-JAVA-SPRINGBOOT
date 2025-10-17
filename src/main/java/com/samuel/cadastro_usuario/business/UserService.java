package com.samuel.cadastro_usuario.business;

import com.samuel.cadastro_usuario.infrastructure.entitys.User;
import com.samuel.cadastro_usuario.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;
    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public void saveUser(User user) {
        repository.saveAndFlush(user);
    }

    public User getUserByEmail(String email) {
        return repository.getUserByEmail(email).orElseThrow(
                () -> new RuntimeException("Email not found")
        );
    }

    public void deleteUserByEmail(String email) {
        repository.deleteUserByEmail(email);
    }

    public void updateUserById(Integer id, User user) {
        User userEntity = repository.findById(id).orElseThrow(() ->
                new RuntimeException("User not found"));
        User updatedUser = User.builder()
                .email(user.getEmail() != null ?
                        user.getEmail() : userEntity.getEmail())
                .name(user.getName() != null ?
                        user.getName() : userEntity.getName())
                .id(userEntity.getId())
                .build();

        repository.saveAndFlush(updatedUser);
    }
}
