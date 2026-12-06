package com.Libreria.Libreria.aplication.port.in;

import com.Libreria.Libreria.domain.model.Book;
import com.Libreria.Libreria.domain.model.User;



public interface CalificarLibroUseCase {

    Boolean calificarLibro(Long idUsuario, Long idLibro , Integer calificacion);

}
