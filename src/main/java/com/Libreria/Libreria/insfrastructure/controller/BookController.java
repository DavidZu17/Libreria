    package com.Libreria.Libreria.insfrastructure.controller;

    import com.Libreria.Libreria.aplication.port.in.*;
    import com.Libreria.Libreria.domain.model.Book;
    import com.Libreria.Libreria.domain.model.BookTopPromedio;
    import com.Libreria.Libreria.insfrastructure.controller.dto.*;
    import jakarta.validation.Valid;
    import lombok.RequiredArgsConstructor;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;


    import java.util.List;


    @RestController
    @RequestMapping("/libreria/book")
    @RequiredArgsConstructor
    public class BookController {

        private final CreateBookUseCase createBookUseCase;
        private final ListBookUseCase listBookUseCase;
        private final CalificationBookUseCase calificationBookUseCase;
        private final FindTop5BooksUseCase findTop5BooksUseCase;


        @PostMapping
        public ResponseEntity<BookResponse> createBook(@Valid @RequestBody BookRequest bookRequest) {

            Book book = Book.builder()
                    .nombre(bookRequest.getNombre())
                    .anoPublicacion(bookRequest.getAnoPublicacion())
                    .autor(bookRequest.getAutor())
                    .genero(bookRequest.getGenero())
                    .descripcion(bookRequest.getDescripcion())
                    .build();

            Book saved = createBookUseCase.createBook(book);

            return ResponseEntity.status(HttpStatus.CREATED).body( BookResponse.from(saved));
        }

        @GetMapping("/book")
        public ResponseEntity<List<BookResponse>> listAll(){
            List<BookResponse> listBookResponse = listBookUseCase.listAll()
                    .stream()
                    .map(BookResponse::from)
                    .toList();
            return ResponseEntity.status(HttpStatus.OK).body(listBookResponse);
        }


        @PostMapping("/calificar")
        public ResponseEntity<CalificarResponse> calificarLibro(@Valid @RequestBody CalificarRequest calificarRequest) {
           Boolean registroCalificacion =  calificationBookUseCase.calificarLibro( calificarRequest.getIdUsuario(),calificarRequest.getIdBook(), calificarRequest.getCalificacion());

           if (!registroCalificacion)
               return ResponseEntity.badRequest().body(CalificarResponse.builder().mensajeCalificacion("No Se pudo hacer el registro de la calificacion al libro").build());

            return ResponseEntity.status(HttpStatus.CREATED).body(CalificarResponse.builder().mensajeCalificacion("Se registro correctamente la calificacion").build());
        }

        @GetMapping("/top5libros")
        public ResponseEntity<List<BookTopPromedioResponse>> top5Books(
                @RequestParam(required = false) String genre) {

            List<BookTopPromedio> topLibros;

            if (genre != null && !genre.isBlank()) {
                topLibros = findTop5BooksUseCase.findTop5BooksByGenre(genre.trim());
            } else {
                topLibros = findTop5BooksUseCase.findTop5Books();
            }

            List<BookTopPromedioResponse> listaResponse = topLibros.stream()
                    .map(BookTopPromedioResponse::from)
                    .toList();

            return ResponseEntity.status(HttpStatus.OK).body(listaResponse);
        }

    }
