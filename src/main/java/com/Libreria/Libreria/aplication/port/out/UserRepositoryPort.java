package com.Libreria.Libreria.aplication.port.out;

import com.Libreria.Libreria.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepositoryPort {
    User createUser(User user );
    List<User> listUsers();
    Optional<User> getUserByIdUseCase(Long id);

}
