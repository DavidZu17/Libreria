package com.Libreria.Libreria.insfrastructure.persistence;


import com.Libreria.Libreria.domain.model.BookTopPromedio;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class BookTopPromedioPersistenceMapper {

    public Optional<BookTopPromedio> toDomain(TopBookPromedioProjection projection) {
        if (projection == null) return Optional.empty();

        return Optional.of(
                BookTopPromedio.builder()
                        .id(projection.getIdLibro())
                        .nameBook(projection.getNameLibro())
                        .promedio(projection.getPromedio())
                        .build()
        );
    }
}
