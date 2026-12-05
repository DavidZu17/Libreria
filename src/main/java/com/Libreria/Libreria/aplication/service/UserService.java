package com.Libreria.Libreria.aplication.service;

import com.Libreria.Libreria.aplication.port.in.CreateUserUseCase;
import com.Libreria.Libreria.aplication.port.in.ListUserUseCase;
import com.Libreria.Libreria.aplication.port.out.UserRepositoryPort;
import com.Libreria.Libreria.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements CreateUserUseCase, ListUserUseCase {
    private final UserRepositoryPort userRepositoryPort;

    @Override
    public User createUser(User user) {
        return userRepositoryPort.createUser(user);
    }

    @Override
    public List<User> listUsers() {
        return userRepositoryPort.listUsers();
    }
}
