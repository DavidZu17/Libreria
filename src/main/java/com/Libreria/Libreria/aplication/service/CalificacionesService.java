package com.Libreria.Libreria.aplication.service;


import com.Libreria.Libreria.aplication.port.in.CalificationBookUseCase;
import com.Libreria.Libreria.aplication.port.in.GetBookByIdUseCase;
import com.Libreria.Libreria.aplication.port.in.GetUserByIdUseCase;
import com.Libreria.Libreria.aplication.port.out.CalificacionesRepositoryPort;
import com.Libreria.Libreria.domain.model.Book;
import com.Libreria.Libreria.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CalificacionesService implements CalificationBookUseCase {

    private final CalificacionesRepositoryPort  calificacionesRepositoryPort ;
    private final GetBookByIdUseCase  getBookByIdUseCase;
    private final GetUserByIdUseCase   getUserByIdUseCase;

    @Override
    public Boolean calificarLibro(Long usuario, Long libro , Integer calificacion) {

        // if( usuario == null || libro == null || calificacion == null ) return false;

        Optional<Book> libroBuscado = getBookByIdUseCase.getBookById(libro);
        Optional<User> usuarioBuscado = getUserByIdUseCase.getUserByIdUseCase( usuario );

        if(libroBuscado.isEmpty() || usuarioBuscado.isEmpty() ) return false;

        return calificacionesRepositoryPort.calificarLibro(usuario, libro , calificacion);
    }
}
