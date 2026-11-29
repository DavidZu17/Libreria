package com.Libreria.Libreria.insfrastructure.persistence;

import com.Libreria.Libreria.domain.model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.never;
import static org.mockito.BDDMockito.then;

@ExtendWith(MockitoExtension.class)
class JpaBookRepositoryAdapterTest {

    @Mock
    private SpringDataBookRepository springDataBookRepository;

    @Mock
    private BookPersistenceMapper mapper;

    @InjectMocks
    private JpaBookRepositoryAdapter adapter;

    private Book book;
    private BookEntity entity;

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

        entity = BookEntity.builder()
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
    }

    @Test
    void deberiaGuardarLibroCuandoMapperYRepositorioRespondenBien() {
        // given
        given(mapper.toEntity(book)).willReturn(Optional.of(entity));
        given(springDataBookRepository.save(entity)).willReturn(entity);
        given(mapper.toDomain(entity)).willReturn(Optional.of(book));

        // when
        Book resultado = adapter.save(book);

        // then
        assertThat(resultado).isNotNull();
        assertThat(resultado.getNombre()).isEqualTo("Cien años de soledad");
        then(mapper).should().toEntity(book);
        then(springDataBookRepository).should().save(entity);
        then(mapper).should().toDomain(entity);
    }

    @Test
    void deberiaLanzarIllegalArgumentExceptionCuandoNoSePuedeMapearAEntity() {
        // given
        given(mapper.toEntity(book)).willReturn(Optional.empty());

        // when & then
        assertThatThrownBy(() -> adapter.save(book))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("No se puede mapear un Book nulo a BookEntity");

        then(springDataBookRepository).should(never()).save(any());
    }

    @Test
    void deberiaLanzarIllegalStateExceptionCuandoNoSePuedeMapearADomainTrasGuardar() {
        // given
        given(mapper.toEntity(book)).willReturn(Optional.of(entity));
        given(springDataBookRepository.save(entity)).willReturn(entity);
        given(mapper.toDomain(entity)).willReturn(Optional.empty());

        // when & then
        assertThatThrownBy(() -> adapter.save(book))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("No se pudo mapear BookEntity a Book después de guardar");
    }

    @Test
    void deberiaListarLibrosMapeadosDesdeElRepositorio() {
        // given
        given(springDataBookRepository.findAll()).willReturn(List.of(entity));
        given(mapper.toDomain(entity)).willReturn(Optional.of(book));

        // when
        List<Book> resultado = adapter.listAll();

        // then
        assertThat(resultado).hasSize(1);
        assertThat(resultado.get(0).getNombre()).isEqualTo("Cien años de soledad");
        then(springDataBookRepository).should().findAll();
        then(mapper).should().toDomain(entity);
    }
}