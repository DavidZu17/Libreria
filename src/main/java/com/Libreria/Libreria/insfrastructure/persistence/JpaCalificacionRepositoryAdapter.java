package com.Libreria.Libreria.insfrastructure.persistence;


import com.Libreria.Libreria.aplication.port.out.BookTopPromedioRepositoryPort;
import com.Libreria.Libreria.aplication.port.out.CalificacionesRepositoryPort;
import com.Libreria.Libreria.domain.model.BookTopPromedio;
import com.Libreria.Libreria.domain.model.Calificacion;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class JpaCalificacionRepositoryAdapter implements CalificacionesRepositoryPort , BookTopPromedioRepositoryPort {

    private final SpringDataCalificacionLibroRepository springDataCalificacionLibroRepository;
    private final CalificacionPersistenceMapper  calificacionPersistenceMapper;
    private final BookTopPromedioPersistenceMapper bookTopPromedioPersistenceMapper;


    @Override
    public Calificacion SaveCalificacionLibro( Calificacion calificacion) {

        CalificacionEntity entity = calificacionPersistenceMapper.toEntity(calificacion).get();

        CalificacionEntity calificacionGuardada =springDataCalificacionLibroRepository.save(entity);

        return calificacionPersistenceMapper.toDomain(calificacionGuardada)
                .orElseThrow(() -> new IllegalStateException("No se pudo mapear calificacionGuardada después de guardar"));
    }

    @Override
    public Optional<Calificacion> findByUserIdAndBookId(Long usuarioId, Long libroId) {
        return  springDataCalificacionLibroRepository
                .findByUser_IdAndBook_Id(usuarioId, libroId)
                .flatMap(calificacionPersistenceMapper::toDomain);
    }

    @Override
    public List<BookTopPromedio> findTop5Books() {
        return springDataCalificacionLibroRepository.findTop5Books().stream()
                .flatMap(projection -> bookTopPromedioPersistenceMapper.toDomain(projection).stream())
                .toList();
    }

    @Override
    public List<BookTopPromedio> findTop5BooksByGenre(String genre) {
        return springDataCalificacionLibroRepository.findTop5BooksByGenero(genre).stream()
                .flatMap(projection -> bookTopPromedioPersistenceMapper.toDomain(projection).stream())
                .toList();
    }
}
