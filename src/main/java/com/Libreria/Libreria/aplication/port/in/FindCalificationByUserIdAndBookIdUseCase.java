package com.Libreria.Libreria.aplication.port.in;

import com.Libreria.Libreria.domain.model.Calificacion;
import java.util.Optional;

public interface FindCalificationByUserIdAndBookIdUseCase {
    Optional<Calificacion> findByUserIdAndBookId(Long usuarioId, Long libroId);
}
