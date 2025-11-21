package com.system.user.service.authenticationUser;

import com.system.user.config.security.JwtTokenProvider;
import com.system.user.dto.authenticationUser.in.CreateLogin;
import com.system.user.dto.authenticationUser.out.CreateLoginResponse;
import com.system.user.dto.authenticationUser.out.CreateLoginUserOut;
import com.system.user.model.UserEntity;
import com.system.user.service.authenticationUser.port.in.AuthenticationUserPortIn;
import com.system.user.service.authenticationUser.port.out.AuthenticationUserPortOut;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ServiceAuthenticationUser implements AuthenticationUserPortIn {


    private final AuthenticationUserPortOut integrator;
    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder;

    @Override
    public CreateLoginResponse authenticationUser(CreateLogin request) {
        CreateLoginUserOut loginOut = new CreateLoginUserOut(request.getUsername(), request.getPassword());

        UserEntity user = integrator.createLoginUser(loginOut);

        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new SecurityException("Credenciais inválidas");
        }

        String token = jwtTokenProvider.gerarToken(user.getEmail(), user.getRole().name());
        return new CreateLoginResponse(token, user.getRole().name());
    }
}

