package com.Libreria.Libreria.aplication.port.in;


public interface CalificationBookUseCase {

    Boolean calificarLibro(Long idUsuario, Long idLibro , Integer calificacion);

}
