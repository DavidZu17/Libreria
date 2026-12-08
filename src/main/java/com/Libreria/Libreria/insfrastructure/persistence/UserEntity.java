package com.Libreria.Libreria.insfrastructure.persistence;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table( name = "app_user" )
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column( nullable = false )
    private String nombre;

    @Column( nullable = false, unique = true )
    private String email;

    @OneToMany(fetch = FetchType.LAZY,  mappedBy = "user")
    private List<CalificacionEntity> calificaciones;


}
