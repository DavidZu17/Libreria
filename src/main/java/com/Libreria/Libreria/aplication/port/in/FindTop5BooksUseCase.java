package com.Libreria.Libreria.aplication.port.in;
import com.Libreria.Libreria.domain.model.BookTopPromedio;
import java.util.List;

public interface FindTop5BooksUseCase {

    List<BookTopPromedio> findTop5Books();
    List<BookTopPromedio> findTop5BooksByGenre(String genre);
}
