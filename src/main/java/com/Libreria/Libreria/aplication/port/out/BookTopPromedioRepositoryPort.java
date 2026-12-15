package com.Libreria.Libreria.aplication.port.out;

import com.Libreria.Libreria.domain.model.BookTopPromedio;

import java.util.List;

public interface BookTopPromedioRepositoryPort {
    List<BookTopPromedio> findTop5Books();
    List<BookTopPromedio> findTop5BooksByGenre(String genre);

}
