package com.Libreria.Libreria.aplication.port.out;

import com.Libreria.Libreria.domain.model.Book;
import com.Libreria.Libreria.domain.model.User;

import java.util.List;

public interface UserRepositoryPort {
    User createUser(User user );
    List<User> listUsers();
    Boolean calificarLibro(Long usuario, Long libro, Integer calificacion);
}
