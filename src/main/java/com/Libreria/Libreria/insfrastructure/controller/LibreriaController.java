    package com.Libreria.Libreria.insfrastructure.controller;

    import com.Libreria.Libreria.aplication.port.in.*;
    import com.Libreria.Libreria.domain.model.Book;
    import com.Libreria.Libreria.domain.model.User;
    import com.Libreria.Libreria.insfrastructure.controller.dto.*;
    import com.Libreria.Libreria.insfrastructure.persistence.UserEntity;
    import jakarta.validation.Valid;
    import lombok.RequiredArgsConstructor;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;


    import java.util.List;


    @RestController
    @RequestMapping("/libreria")
    @RequiredArgsConstructor
    public class LibreriaController {

        private final CreateBookUseCase createBookUseCase;
        private final ListBookUseCase listBookUseCase;
        private final CreateUserUseCase createUserUseCase;
        private final ListUserUseCase listUserUseCase;
        private final CalificarLibroUseCase calificarLibroUseCase;


        @PostMapping("/book")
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

        @PostMapping("/user")
        public ResponseEntity<UserResponse> createUser ( @Valid @RequestBody UserRequest userRequest) {
            User user = User.builder()
                    .nombre(userRequest.getNombre())
                    .email(userRequest.getEmail())
                    .build();
            User saved = createUserUseCase.createUser( user );

            return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from ( saved ));
        }

        @GetMapping("/user")
        public ResponseEntity<List<UserResponse>> listUsers(){

            List<UserResponse> listUserResponse = listUserUseCase.listUsers()
                    .stream()
                    .map(UserResponse::from)
                    .toList();

            return ResponseEntity.status(HttpStatus.OK).body(listUserResponse);
        }

        @PostMapping("/user/calificar")
        public ResponseEntity<CalificarResponse>  calificarUser(@Valid @RequestBody CalificarRequest calificarRequest) {
           Boolean registroCalificacion =  calificarLibroUseCase.calificarLibro( calificarRequest.getIdUsuario(),calificarRequest.getIdBook(), calificarRequest.getCalificacion());

           if (!registroCalificacion)
               return ResponseEntity.badRequest().body(CalificarResponse.builder().mensajeCalificacion("No Se pudo hacer el registro de la calificacion al libro").build());

            return ResponseEntity.status(HttpStatus.CREATED).body(CalificarResponse.builder().mensajeCalificacion("Se registro correctamente la calificacion").build());
        }

    }
