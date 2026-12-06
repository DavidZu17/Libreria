package com.Libreria.Libreria.insfrastructure.controller.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter

public class CalificarRequest {

    @Positive(message = "El idUsuario debe de ser un numero positivo")
    @NotNull(message = "El idUsuario es obligatorio")
    private Long idUsuario;

    @Positive(message = "El idBook debe de ser un numero positivo")
    @NotNull(message = "El idBook es obligatorio")
    private Long idBook ;

    @Positive(message = "La calificacion debe de ser un numero positivo")
    @NotNull(message = "La calificacion es Obligatoria")
    @Min(value = 1, message = "La puntuación mínima es 1")
    @Max(value = 5, message = "La puntuación máxima es 5")
    private Integer calificacion;

}

