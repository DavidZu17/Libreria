package com.Libreria.Libreria.domain.model;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode( onlyExplicitlyIncluded = true )
public class Calificacion {

    @EqualsAndHashCode.Include
    private Long id;
    private Long usuarioId;
    private Long bookId;
    private Integer calificacion;
}
