package com.system.user.infrastructure.authenticationUser;

import com.system.user.dto.authenticationUser.out.CreateLoginUserOut;
import com.system.user.model.UserEntity;
import com.system.user.repository.UserRepository;
import com.system.user.service.authenticationUser.port.out.AuthenticationUserPortOut;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class IntegratorAuth implements AuthenticationUserPortOut {

    private final UserRepository repository;

    @Override
    public UserEntity createLoginUser(CreateLoginUserOut request) {
        return repository.findByUsername(request.getUsername()).orElse(null);
    }
}
