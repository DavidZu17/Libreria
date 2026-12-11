package com.Libreria.Libreria.insfrastructure.persistence;


import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;

import java.util.List;

@Entity
@Table( name = "calification",  uniqueConstraints = { @UniqueConstraint(columnNames = {"id_usuario","id_libro"})})
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CalificacionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(1)@Max(5)
    private Integer calificacion;

    @ManyToOne(fetch = FetchType.LAZY , optional = false )
    @JoinColumn( name = "id_usuario" , nullable = false)
    private UserEntity user;


    @ManyToOne(fetch = FetchType.LAZY , optional = false )
    @JoinColumn( name = "id_libro" , nullable = false)
    private BookEntity  book;

}
