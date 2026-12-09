package com.Libreria.Libreria.aplication.port.out;

import com.Libreria.Libreria.domain.model.Calificacion;

import java.util.Optional;

public interface CalificacionesRepositoryPort {

    Optional<Calificacion> SaveCalificacionLibro(Long idCalificacion , Long usuario, Long libro, Integer calificacion);
    Optional<Calificacion> findByUser_IdAndBook_Id(Long usuarioId, Long libroId);

}
