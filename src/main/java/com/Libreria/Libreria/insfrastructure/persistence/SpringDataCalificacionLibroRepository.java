package com.Libreria.Libreria.insfrastructure.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpringDataCalificacionLibroRepository extends JpaRepository<CalificacionEntity, Long> {

    Optional<CalificacionEntity> findByUser_IdAndBook_Id(Long usuarioId, Long libroId);
}
