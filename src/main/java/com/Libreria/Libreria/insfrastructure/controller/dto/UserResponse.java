package com.Libreria.Libreria.insfrastructure.controller.dto;

import com.Libreria.Libreria.domain.model.User;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class UserResponse {
    private Long id;
    private String nombre;
    private String email;

    public static UserResponse from( User user) {
        return UserResponse.builder()
                .id(user.getId())
                .nombre(user.getNombre())
                .email(user.getEmail())
                .build();
    }

}
