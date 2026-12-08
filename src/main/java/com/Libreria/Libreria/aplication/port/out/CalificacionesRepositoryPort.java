package com.Libreria.Libreria.aplication.port.out;

public interface CalificacionesRepositoryPort {

    Boolean calificarLibro(Long usuario, Long libro, Integer calificacion);

}
