package com.system.user.infrastructure.user;

import com.system.user.dto.user.out.CreateUserRequestOutDTO;
import com.system.user.model.UserEntity;
import com.system.user.repository.UserRepository;
import com.system.user.service.user.port.out.UserPortOut;
import com.system.user.shared.EnumRole;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class Integrator implements UserPortOut {

    private final UserRepository repository;

    @Override
    public UserEntity createUser(CreateUserRequestOutDTO requestBody) {

        var user = UserEntity.builder()
                .id(requestBody.getId())
                .username(requestBody.getUsername())
                .email(requestBody.getEmail())
                .password(requestBody.getPassword())
                .role(EnumRole.USER)
                .build();

        return repository.save(user);
    }

    @Override
    public UserEntity createAdminUser(CreateUserRequestOutDTO requestBody) {

        var user = UserEntity.builder()
                .id(requestBody.getId())
                .username(requestBody.getUsername())
                .email(requestBody.getEmail())
                .password(requestBody.getPassword())
                .role(EnumRole.ADMIN)
                .build();

        return repository.save(user);
    }

    @Override
    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public boolean existsByUsername(String username) {
        return repository.existsByUsername(username);
    }

}
