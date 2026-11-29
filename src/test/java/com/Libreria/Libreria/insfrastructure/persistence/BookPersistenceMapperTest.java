package com.Libreria.Libreria.insfrastructure.persistence;

import com.Libreria.Libreria.domain.model.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class BookPersistenceMapperTest {

    private BookPersistenceMapper bookPersistenceMapper = new BookPersistenceMapper();

    @Test
    void deberiaDevolverUnOptionalTipoDomainCuandoSeEnviaUnEntity() {
       // given
        BookEntity entity = BookEntity.builder()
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
       //when
        Optional<Book> resultado =  bookPersistenceMapper.toDomain(entity);
       //then
        assertTrue(resultado.isPresent());
        assertEquals(resultado.get().getId(),resultado.get().getId());
        assertEquals(resultado.get().getNombre(), entity.getNombre());
        assertEquals(resultado.get().getAnoPublicacion(),resultado.get().getAnoPublicacion());
        assertEquals(resultado.get().getAutor(),resultado.get().getAutor());
        assertEquals(resultado.get().getGenero(),resultado.get().getGenero());
        assertEquals(resultado.get().getDescripcion(),resultado.get().getDescripcion());
    }

    @Test
    void deberiaDevolverEmptyCuandoEntityEsNull() {
        //given  //when
        Optional<Book> resultado =  bookPersistenceMapper.toDomain(null);
        //then
        assertTrue(resultado.isEmpty());
    }

    @Test
    void deberiaDevolverUnOptionalTipoEntityCuandoSeEnviaUnBook() {
        //given
        Book book =  Book.builder()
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
        //when
        Optional<BookEntity> resultado =  bookPersistenceMapper.toEntity(book);

        //then
        assertTrue(resultado.isPresent());
        assertEquals(resultado.get().getId(),resultado.get().getId());
        assertEquals(resultado.get().getNombre(), resultado.get().getNombre());
        assertEquals(resultado.get().getAnoPublicacion(),resultado.get().getAnoPublicacion());
        assertEquals(resultado.get().getAutor(),resultado.get().getAutor());
        assertEquals(resultado.get().getGenero(),resultado.get().getGenero());
        assertEquals(resultado.get().getDescripcion(),resultado.get().getDescripcion());
    }

    @Test
    void deberiaDevolverEmptyCuandoBookEsNull() {
        //given  //when
        Optional<BookEntity> resultado = bookPersistenceMapper.toEntity(null);
        //then
        assertTrue(resultado.isEmpty());
    }
}