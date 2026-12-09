package com.Libreria.Libreria.insfrastructure.persistence;

import com.Libreria.Libreria.domain.model.Calificacion;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class CalificacionPersistenceMapper {

    public Optional<Calificacion> toDomain(CalificacionEntity entity) {
        if (entity == null) {
            return Optional.empty();
        }
        if (entity.getUser() == null || entity.getUser().getId() == null) {
            throw new IllegalArgumentException("La calificación debe tener un usuario válido");
        }
        if (entity.getBook() == null || entity.getBook().getId() == null) {
            throw new IllegalArgumentException("La calificación debe tener un libro válido");
        }

        return Optional.of(
                Calificacion.builder()
                        .id(entity.getId())
                        .calificacion(entity.getCalificacion())
                        .usuarioId(entity.getUser().getId())
                        .bookId(entity.getBook().getId())
                        .build()
        );
    }

    public Optional<CalificacionEntity> toEntity(Calificacion domain) {
        if (domain == null) {
            return Optional.empty();
        }
        if (domain.getUsuarioId() == null) {
            throw new IllegalArgumentException("La calificación debe tener un userId válido");
        }
        if (domain.getBookId() == null) {
            throw new IllegalArgumentException("La calificación debe tener un bookId válido");
        }

        UserEntity userEntity = UserEntity.builder()
                .id(domain.getUsuarioId())
                .build();

        BookEntity bookEntity = BookEntity.builder()
                .id(domain.getBookId())
                .build();

        return Optional.of(
                CalificacionEntity.builder()
                        .id(domain.getId())
                        .calificacion(domain.getCalificacion())
                        .user(userEntity)
                        .book(bookEntity)
                        .build()
        );
    }

}
