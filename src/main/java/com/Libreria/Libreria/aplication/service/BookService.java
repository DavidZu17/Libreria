package com.Libreria.Libreria.aplication.service;
import com.Libreria.Libreria.aplication.port.in.CreateBookUseCase;
import com.Libreria.Libreria.aplication.port.in.GetBookByIdUseCase;
import com.Libreria.Libreria.aplication.port.in.ListBookUseCase;
import com.Libreria.Libreria.aplication.port.out.BookRepositoryPort;
import com.Libreria.Libreria.domain.model.Book;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService implements CreateBookUseCase , ListBookUseCase , GetBookByIdUseCase {

    private final BookRepositoryPort bookRepositoryPort;


    @Override
    public Book createBook(Book book) {

        return bookRepositoryPort.save(book);
    }

    @Override
    public List<Book> listAll() {

        return bookRepositoryPort.listAll();
    }


    @Override
    public Optional<Book> getBookById(Long id) {
        return bookRepositoryPort.getBookById(id);
    }
}
