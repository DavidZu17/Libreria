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
    public Calificacion SaveCalificacionLibro( Calificacion calificacion) {


        UserEntity userEntityId = UserEntity.builder()
                .id(calificacion.getUsuarioId())
                .build();

        BookEntity bookEntityId = BookEntity.builder()
                .id(calificacion.getBookId())
                .build();

        CalificacionEntity entity = CalificacionEntity.builder()
                .id(calificacion.getId())
                .calificacion(calificacion.getCalificacion())
                .user(userEntityId)
                .book(bookEntityId)
                .build();

        CalificacionEntity calificacionGuardada =springDataCalificacionLibroRepository.save(entity);

        return calificacionPersistenceMapper.toDomain(calificacionGuardada)
                .orElseThrow(() -> new IllegalStateException("No se pudo mapear calificacionGuardada después de guardar"));
    }

    @Override
    public Optional<Calificacion> findByUserIdAndBookId(Long usuarioId, Long libroId) {
        return  springDataCalificacionLibroRepository
                .findByUser_IdAndBook_Id(usuarioId, libroId)
                .flatMap(calificacionPersistenceMapper::toDomain);
    }


}
