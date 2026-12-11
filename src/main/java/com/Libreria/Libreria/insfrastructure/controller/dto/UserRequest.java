package com.Libreria.Libreria.insfrastructure.controller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
public class UserRequest {

    @NotBlank( message = "Nombre es obligatorio")
    private String nombre;


    @Email( message = "Debe de ser un correo valido")
    @NotBlank( message = "Correo Electronico es obligatorio")
    private String email;


}
