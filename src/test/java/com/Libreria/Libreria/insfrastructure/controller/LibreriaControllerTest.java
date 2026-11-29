package com.Libreria.Libreria.insfrastructure.controller;

import com.Libreria.Libreria.aplication.port.in.CreateBookUseCase;
import com.Libreria.Libreria.aplication.port.in.ListBookUseCase;
import com.Libreria.Libreria.domain.model.Book;
import com.Libreria.Libreria.insfrastructure.controller.dto.BookRequest;
import com.Libreria.Libreria.insfrastructure.controller.dto.BookResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
class LibreriaControllerTest {

    @Mock
    private CreateBookUseCase createBookUseCase;

    @Mock
    private ListBookUseCase listBookUseCase;

    @InjectMocks
    private LibreriaController controller;

    private Book book;
    private BookRequest request;

    @BeforeEach
    void setUp() {
        book = Book.builder()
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

        request = new BookRequest();
        request.setNombre("Cien años de soledad");
        request.setAnoPublicacion(1967);
        request.setAutor("Gabriel Garcia Marquez");
        request.setGenero("Realismo mágico");
        request.setDescripcion("novela del escritor colombiano " +
                "Gabriel García Márquez, publicada en 1967, " +
                "que narra la historia de siete generaciones " +
                "de la familia Buendía en el pueblo ficticio de Macondo");
    }

    @Test
    void deberiaCrearLibroYRetornarCreated() {
        // given
        given(createBookUseCase.createBook(any(Book.class))).willReturn(book);

        // when
        ResponseEntity<BookResponse> response = controller.createBook(request);

        // then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getNombre()).isEqualTo("Cien años de soledad");
        then(createBookUseCase).should().createBook(any(Book.class));
    }

    @Test
    void deberiaListarLibrosYRetornarOk() {
        // given
        given(listBookUseCase.listAll()).willReturn(List.of(book));

        // when
        ResponseEntity<List<BookResponse>> response = controller.listAll();

        // then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).hasSize(1);
        assertThat(response.getBody().get(0).getNombre()).isEqualTo("Cien años de soledad");
        then(listBookUseCase).should().listAll();
    }
}