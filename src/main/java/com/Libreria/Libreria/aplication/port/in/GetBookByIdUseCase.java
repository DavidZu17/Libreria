package com.Libreria.Libreria.aplication.port.in;

import com.Libreria.Libreria.domain.model.Book;

import java.util.Optional;

public interface GetBookByIdUseCase {
    Optional<Book> getBookById(Long id);
}
