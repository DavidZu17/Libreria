package com.Libreria.Libreria.domain.model;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode( onlyExplicitlyIncluded = true )
public class User {

    @EqualsAndHashCode.Include
    private Long id;
    private String nombre;
    private String email;

}


