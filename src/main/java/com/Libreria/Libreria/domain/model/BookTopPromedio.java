package com.Libreria.Libreria.domain.model;

import lombok.*;

import java.math.BigDecimal;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode( onlyExplicitlyIncluded = true )
public class BookTopPromedio {

    @EqualsAndHashCode.Include
    private Long id;
    private String nameBook ;
    private BigDecimal promedio ;
}
