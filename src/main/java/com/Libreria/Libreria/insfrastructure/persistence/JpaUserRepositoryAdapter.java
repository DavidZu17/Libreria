package com.Libreria.Libreria.insfrastructure.persistence;

import com.Libreria.Libreria.aplication.port.out.UserRepositoryPort;
import com.Libreria.Libreria.domain.model.Book;
import com.Libreria.Libreria.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaUserRepositoryAdapter implements UserRepositoryPort {

    private final SpringDataUserRepository springDataUserRepository;
    private final SpringDataCalificacionLibroRepository springDataCalificacionLibroRepository;
    private final SpringDataBookRepository springDataBookRepository;
    private final UserPersistenceMapper mapperUser;


    @Override
    public User createUser(User user) {

        UserEntity entity = mapperUser.toEntity( user ).
                orElseThrow( () -> new IllegalArgumentException("No se puede mapear un User nulo a UserEntity"));

        UserEntity saved = springDataUserRepository.save(entity);

        return mapperUser.toDomain(saved)
                .orElseThrow(() -> new IllegalStateException("No se pudo mapear UserEntity a User después de guardar"));
    }

    @Override
    public List<User> listUsers() {
        return springDataUserRepository.findAll()
                .stream()
                .map(mapperUser::toDomain)
                .flatMap(Optional::stream)
                .toList();
    }

    @Override
    public Boolean calificarLibro(Long usuario, Long libro , Integer calificacion) {
        if( usuario == null || libro == null || calificacion == null ) return false;

        if (!springDataUserRepository.existsById(usuario) || !springDataBookRepository.existsById(libro)) {
            return false;
        }

        UserEntity userEntityId = UserEntity.builder()
                .id(usuario)
                .build();

        BookEntity bookEntityId = BookEntity.builder()
                .id(libro)
                .build();

        CalificacionEntity entity = CalificacionEntity.builder()
                .calificacion(calificacion)
                .user(userEntityId)
                .book(bookEntityId)
                .build();

        CalificacionEntity calificacionEntity = springDataCalificacionLibroRepository.save(entity);
        return calificacionEntity.getId() != null;
    }
}
