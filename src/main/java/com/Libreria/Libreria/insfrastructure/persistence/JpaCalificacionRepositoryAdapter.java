package com.Libreria.Libreria.insfrastructure.persistence;


import com.Libreria.Libreria.aplication.port.out.BookRepositoryPort;
import com.Libreria.Libreria.aplication.port.out.CalificacionesRepositoryPort;
import com.Libreria.Libreria.domain.model.Book;
import com.Libreria.Libreria.domain.model.Calificacion;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaCalificacionRepositoryAdapter implements CalificacionesRepositoryPort {

    private final SpringDataCalificacionLibroRepository springDataCalificacionLibroRepository;
    private final CalificacionPersistenceMapper  calificacionPersistenceMapper;


    @Override
    public Optional<Calificacion> SaveCalificacionLibro(Long idCalificacion, Long usuario, Long libro , Integer calificacion) {


        UserEntity userEntityId = UserEntity.builder()
                .id(usuario)
                .build();

        BookEntity bookEntityId = BookEntity.builder()
                .id(libro)
                .build();

        CalificacionEntity entity = CalificacionEntity.builder()
                .id(idCalificacion)
                .calificacion(calificacion)
                .user(userEntityId)
                .book(bookEntityId)
                .build();

        CalificacionEntity calificacionGuardada =springDataCalificacionLibroRepository.save(entity);

        return calificacionPersistenceMapper.toDomain(calificacionGuardada);
    }

    @Override
    public Optional<Calificacion> findByUser_IdAndBook_Id(Long usuarioId, Long libroId) {
        return  springDataCalificacionLibroRepository
                .findByUser_IdAndBook_Id(usuarioId, libroId)
                .flatMap(calificacionPersistenceMapper::toDomain);
    }


}
