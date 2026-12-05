package com.Libreria.Libreria.insfrastructure.persistence;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table ( name = "libro" )
@Builder
@Getter
@Setter 
@NoArgsConstructor
@AllArgsConstructor
public class BookEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private Integer anoPublicacion;
    private String autor;
    private String genero;
    private String descripcion;

    @OneToMany( fetch = FetchType.LAZY , mappedBy = "book")
    private List<CalificacionEntity> calificaciones;

}
