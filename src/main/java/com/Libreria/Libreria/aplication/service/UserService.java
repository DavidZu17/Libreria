package com.Libreria.Libreria.aplication.service;

import com.Libreria.Libreria.aplication.port.in.CalificarLibroUseCase;
import com.Libreria.Libreria.aplication.port.in.CreateUserUseCase;
import com.Libreria.Libreria.aplication.port.in.ListUserUseCase;
import com.Libreria.Libreria.aplication.port.out.UserRepositoryPort;
import com.Libreria.Libreria.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements CreateUserUseCase, ListUserUseCase , CalificarLibroUseCase {
    private final UserRepositoryPort userRepositoryPort;

    @Override
    public User createUser(User user) {
        return userRepositoryPort.createUser(user);
    }

    @Override
    public List<User> listUsers() {
        return userRepositoryPort.listUsers();
    }

    @Override
    public Boolean calificarLibro(Long usuario, Long libro , Integer calificacion) {
        return userRepositoryPort.calificarLibro(usuario, libro , calificacion);
    }
}
