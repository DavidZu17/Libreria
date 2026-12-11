package com.Libreria.Libreria.aplication.port.out;

import com.Libreria.Libreria.domain.model.Calificacion;

import java.util.Optional;

public interface CalificacionesRepositoryPort {

    Calificacion SaveCalificacionLibro(Calificacion calificacion);
    Optional<Calificacion> findByUserIdAndBookId(Long usuarioId, Long libroId);

}

