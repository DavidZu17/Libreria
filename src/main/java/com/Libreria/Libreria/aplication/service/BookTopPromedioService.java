package com.Libreria.Libreria.aplication.service;

import com.Libreria.Libreria.aplication.port.in.FindTop5BooksUseCase;
import com.Libreria.Libreria.aplication.port.out.BookTopPromedioRepositoryPort;
import com.Libreria.Libreria.domain.model.BookTopPromedio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookTopPromedioService implements FindTop5BooksUseCase {
    private final BookTopPromedioRepositoryPort bookTopPromedioRepositoryPort;


    @Override
    public List<BookTopPromedio> findTop5Books() {
        return bookTopPromedioRepositoryPort.findTop5Books();
    }

    @Override
    public List<BookTopPromedio> findTop5BooksByGenre(String genre) {
        return bookTopPromedioRepositoryPort.findTop5BooksByGenre(genre);
    }
}
