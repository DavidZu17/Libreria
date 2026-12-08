package com.Libreria.Libreria.insfrastructure.persistence;


import com.Libreria.Libreria.aplication.port.out.BookRepositoryPort;
import com.Libreria.Libreria.aplication.port.out.CalificacionesRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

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

        CalificacionEntity entity = CalificacionEntity.builder()
                .calificacion(calificacion)
                .user(userEntityId)
                .book(bookEntityId)
                .build();

        CalificacionEntity calificacionEntity = springDataCalificacionLibroRepository.save(entity);
        return calificacionEntity.getId() != null;
    }


}
