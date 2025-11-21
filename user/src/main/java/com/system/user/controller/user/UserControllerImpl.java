package com.system.user.controller.user;


import com.system.user.dto.user.in.CreateUserDTO;
import com.system.user.dto.user.out.CreateUserResponseDTO;
import com.system.user.service.user.port.in.UserPortIn;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
@Slf4j
@RequiredArgsConstructor
public class UserControllerImpl implements UserController {

    private final UserPortIn service;

    @PostMapping(produces = {"application/json"}, consumes = {"application/json"})
    @Override
    public ResponseEntity<CreateUserResponseDTO> createUser(CreateUserDTO requestBody) {
        CreateUserResponseDTO response = service.createUser(requestBody);
        log.info("[UserController.createUser] Iniciando chamada para criar usuário]");
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping(path = "/admin", produces = {"application/json"}, consumes = {"application/json"})
    @Override
    public ResponseEntity<CreateUserResponseDTO> createUserAdmin(CreateUserDTO requestBody) {
        CreateUserResponseDTO response = service.createAdminUser(requestBody);
        log.info("[UserController.createUserAdmin] Iniciando chamada para criar usuário com privilégios de admin]");
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


}
