package com.Libreria.Libreria.insfrastructure.controller;


import com.Libreria.Libreria.aplication.port.in.CreateUserUseCase;
import com.Libreria.Libreria.aplication.port.in.ListUserUseCase;
import com.Libreria.Libreria.domain.model.User;
import com.Libreria.Libreria.insfrastructure.controller.dto.UserRequest;
import com.Libreria.Libreria.insfrastructure.controller.dto.UserResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libreria/user")
@RequiredArgsConstructor
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final ListUserUseCase listUserUseCase;



    @PostMapping
    public ResponseEntity<UserResponse> createUser (@Valid @RequestBody UserRequest userRequest) {
        User user = User.builder()
                .nombre(userRequest.getNombre())
                .email(userRequest.getEmail())
                .build();
        User saved = createUserUseCase.createUser( user );

        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponse.from ( saved ));
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> listUsers(){

        List<UserResponse> listUserResponse = listUserUseCase.listUsers()
                .stream()
                .map(UserResponse::from)
                .toList();

        return ResponseEntity.status(HttpStatus.OK).body(listUserResponse);
    }
}
