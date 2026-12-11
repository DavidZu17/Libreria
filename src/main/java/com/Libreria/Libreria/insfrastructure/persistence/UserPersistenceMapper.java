package com.Libreria.Libreria.insfrastructure.persistence;

import com.Libreria.Libreria.domain.model.User;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserPersistenceMapper {

    public Optional<User> toDomain(UserEntity userEntity) {
        if (userEntity == null) return Optional.empty();
        return Optional.of(
                User.builder()
                        .id(userEntity.getId())
                        .nombre(userEntity.getNombre())
                        .email(userEntity.getEmail())
                        .build());
    }

    public Optional<UserEntity> toEntity(User user) {
        if (user == null) return Optional.empty();
        return Optional.of(
                UserEntity.builder()
                        .id(user.getId())
                        .nombre(user.getNombre())
                        .email(user.getEmail())
                        .build());
    }
}
