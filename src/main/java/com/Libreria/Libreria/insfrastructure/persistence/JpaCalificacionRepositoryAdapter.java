package com.Libreria.Libreria.insfrastructure.persistence;


import com.Libreria.Libreria.aplication.port.out.BookRepositoryPort;
import com.Libreria.Libreria.aplication.port.out.CalificacionesRepositoryPort;
import com.Libreria.Libreria.domain.model.Book;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaCalificacionRepositoryAdapter implements CalificacionesRepositoryPort {

    private final SpringDataCalificacionLibroRepository springDataCalificacionLibroRepository;


    @Override
    public Boolean calificarLibro(Long usuario, Long libro , Integer calificacion) {

        UserEntity userEntityId = UserEntity.builder()
                .id(usuario)
                .build();

        BookEntity bookEntityId = BookEntity.builder()
                .id(libro)
                .build();

        CalificacionEntity entity = springDataCalificacionLibroRepository
                .findByUser_IdAndBook_Id(usuario, libro)
                .map(existente -> {
                    existente.setCalificacion(calificacion);
                    return existente;
                })
                .orElseGet(() -> {
                    return CalificacionEntity.builder()
                            .calificacion(calificacion)
                            .user(userEntityId)
                            .book(bookEntityId)
                            .build();
                });
        CalificacionEntity calificacionEntity = springDataCalificacionLibroRepository.save(entity);
        return calificacionEntity.getId() != null;
    }




}
