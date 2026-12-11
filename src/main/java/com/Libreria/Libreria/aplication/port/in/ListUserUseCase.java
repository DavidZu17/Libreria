package com.Libreria.Libreria.aplication.port.in;

import com.Libreria.Libreria.domain.model.User;

import java.util.List;

public interface ListUserUseCase {
    List<User> listUsers();
}
