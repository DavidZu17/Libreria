package com.Libreria.Libreria.insfrastructure.controller.dto;


import com.Libreria.Libreria.domain.model.Book;
import com.Libreria.Libreria.domain.model.BookTopPromedio;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class BookTopPromedioResponse {


    private Long id;
    private String nameBook ;
    private BigDecimal promedio ;

    public static BookTopPromedioResponse from(BookTopPromedio bookTopPromedio) {
        return BookTopPromedioResponse.builder()
                .id( bookTopPromedio.getId())
                .nameBook( bookTopPromedio.getNameBook())
                .promedio(bookTopPromedio.getPromedio())
                .build();
    }
}
