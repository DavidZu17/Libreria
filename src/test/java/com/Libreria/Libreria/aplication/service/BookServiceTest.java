package com.Libreria.Libreria.aplication.service;

import com.Libreria.Libreria.aplication.port.out.BookRepositoryPort;
import com.Libreria.Libreria.domain.model.Book;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
     private BookRepositoryPort bookRepositoryPort ;

    @InjectMocks
    BookService bookService;



    @Test
    void deberiaDeCrearLibroCuandoSeGuarda() {
        //given
        Book book = Book.builder()
                .id(1L)
                .nombre("Cien años de soledad")
                .anoPublicacion(1967)
                .autor("Gabriel Garcia Marquez")
                .genero("Realismo mágico")
                .descripcion("novela del escritor colombiano " +
                        "Gabriel García Márquez, publicada en 1967, " +
                        "que narra la historia de siete generaciones " +
                        "de la familia Buendía en el pueblo ficticio de Macondo")
                .build();
        given(bookRepositoryPort.save(book)).willReturn(book);
        //when
        Book resultado = bookService.createBook(book);
        //then
        assertNotNull(resultado);
        assertEquals(book.getId(),resultado.getId());
        assertEquals(book.getNombre(),resultado.getNombre());
        assertEquals(book.getAnoPublicacion(),resultado.getAnoPublicacion());
        assertEquals(book.getAutor(),resultado.getAutor());
        assertEquals(book.getGenero(),resultado.getGenero());
        assertEquals(book.getDescripcion(),resultado.getDescripcion());
        then(bookRepositoryPort).should().save(book);
    }

    @Test
    void deberiaDevolverTodosLosLibrosDelaBD() {
        //given
        Book book = Book.builder()
                .id(1L)
                .nombre("Cien años de soledad")
                .anoPublicacion(1967)
                .autor("Gabriel Garcia Marquez")
                .genero("Realismo mágico")
                .descripcion("novela del escritor colombiano " +
                        "Gabriel García Márquez, publicada en 1967, " +
                        "que narra la historia de siete generaciones " +
                        "de la familia Buendía en el pueblo ficticio de Macondo")
                .build();
        List<Book> lista = List.of(book);
        given(bookRepositoryPort.listAll()).willReturn(lista);
        //when
        List<Book> resultado = bookService.listAll();
        //then
        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getId()).isEqualTo(1L);
        assertThat(resultado.get(0).getAnoPublicacion()).isEqualTo(1967);
        assertThat(resultado.get(0).getNombre()).isEqualTo("Cien años de soledad");
        assertThat(resultado.get(0).getAutor()).isEqualTo("Gabriel Garcia Marquez");
        assertThat(resultado.get(0).getGenero()).isEqualTo("Realismo mágico");
        assertThat(resultado.get(0).getDescripcion()).isEqualTo("novela del escritor colombiano " +
                "Gabriel García Márquez, publicada en 1967, " +
                "que narra la historia de siete generaciones " +
                "de la familia Buendía en el pueblo ficticio de Macondo");
        then(bookRepositoryPort).should().listAll();

    }

    @Test
    void deberiaDevolverVacioSiLaBDEstaVacia(){
        //given
        List<Book> lista = List.of();
        given(bookRepositoryPort.listAll()).willReturn(lista);
        //when
        List<Book> resultado = bookService.listAll();
        //then
        assertThat(resultado).hasSize(0);


    }
}