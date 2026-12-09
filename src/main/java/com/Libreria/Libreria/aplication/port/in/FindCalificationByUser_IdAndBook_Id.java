package com.Libreria.Libreria.aplication.port.in;

import com.Libreria.Libreria.domain.model.Calificacion;
import java.util.Optional;

public interface FindCalificationByUser_IdAndBook_Id {
    Optional<Calificacion> findByUser_IdAndBook_Id(Long usuarioId, Long libroId);
}
