package com.Libreria.Libreria.insfrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SpringDataCalificacionLibroRepository extends JpaRepository<CalificacionEntity, Long> {

    Optional<CalificacionEntity> findByUser_IdAndBook_Id(Long usuarioId, Long libroId);

    @Query(
            value = """
                               SELECT books.id AS id_libro,
                               books.nombre AS name_libro,
                               AVG(calification.calificacion) AS promedio
                               FROM calification
                               INNER JOIN books ON books.id = calification.id_libro
                               GROUP BY books.id, books.nombre
                               ORDER BY promedio DESC
                               LIMIT 5
            """,
            nativeQuery = true
    )
    List<TopBookPromedioProjection> findTop5Books();

    @Query(
            value = """
                               SELECT books.id AS id_libro,
                               books.nombre AS name_libro,
                               AVG(calification.calificacion) AS promedio
                               FROM calification
                               INNER JOIN books ON books.id = calification.id_libro
                               WHERE books.genero = :genero
                               GROUP BY books.id, books.nombre
                               ORDER BY promedio DESC
                               LIMIT 5
        """,
            nativeQuery = true
    )
    List<TopBookPromedioProjection> findTop5BooksByGenero(@Param("genero") String genero);


}
