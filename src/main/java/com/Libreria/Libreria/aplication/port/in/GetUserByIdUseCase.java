package com.Libreria.Libreria.aplication.port.in;


import com.Libreria.Libreria.domain.model.User;

import java.util.Optional;

public interface GetUserByIdUseCase {

    Optional<User> getUserByIdUseCase(Long userId);
}
