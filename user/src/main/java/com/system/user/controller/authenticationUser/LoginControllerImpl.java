package com.system.user.controller.authenticationUser;

import com.system.user.dto.authenticationUser.in.CreateLogin;
import com.system.user.dto.authenticationUser.out.CreateLoginResponse;
import com.system.user.service.authenticationUser.port.in.AuthenticationUserPortIn;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
public class LoginControllerImpl implements LoginController {

    private final AuthenticationUserPortIn service;

    @PostMapping(produces = {"application/json"}, consumes = {"application/json"})
    @Override
    public ResponseEntity<CreateLoginResponse> createUser(CreateLogin requestBody) {
        CreateLoginResponse response = service.authenticationUser(requestBody);
        return ResponseEntity.ok(response);
    }
}
