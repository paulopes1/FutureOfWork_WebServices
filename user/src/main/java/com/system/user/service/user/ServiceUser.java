package com.system.user.service.user;

import com.system.user.dto.user.in.CreateUserDTO;
import com.system.user.dto.user.mapper.UserAdminMapper;
import com.system.user.dto.user.mapper.UserMapper;
import com.system.user.dto.user.out.CreateUserRequestOutDTO;
import com.system.user.dto.user.out.CreateUserResponseDTO;
import com.system.user.exception.BusinessException;
import com.system.user.model.UserEntity;
import com.system.user.service.user.port.in.UserPortIn;
import com.system.user.service.user.port.out.UserPortOut;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ServiceUser implements UserPortIn {

    private final UserPortOut integrator;
    private final UserMapper userMapper;
    private final UserAdminMapper userMapperAdmin;
    private final PasswordEncoder passwordEncoder;


    @Override
    public CreateUserResponseDTO createUser(CreateUserDTO requestBody) {

        CreateUserRequestOutDTO requestOut = userMapper.mapToCreateUserRequestOutDTO(requestBody);

        if (integrator.existsByEmail(requestOut.getEmail())) {
            throw new BusinessException("Usuário já cadastrado com este email");
        }
        if (integrator.existsByUsername(requestOut.getUsername())) {
            throw new BusinessException("Usuário já cadastrado com este username");
        }

        requestOut.setPassword(passwordEncoder.encode(requestOut.getPassword()));

        UserEntity userEntity = integrator.createUser(requestOut);

        return userMapper.mapToCreateUserResponseDTO(userEntity);
    }

    @Override
    public CreateUserResponseDTO createAdminUser(CreateUserDTO requestBody) {
        CreateUserRequestOutDTO requestOut = userMapperAdmin.mapToCreateUserAdminRequestOutDTO(requestBody);

        if (integrator.existsByEmail(requestOut.getEmail())) {
            throw new BusinessException("Usuário já cadastrado com este email");
        }
        if (integrator.existsByUsername(requestOut.getUsername())) {
            throw new BusinessException("Usuário já cadastrado com este username");
        }
        requestOut.setPassword(passwordEncoder.encode(requestOut.getPassword()));

        UserEntity userEntity = integrator.createAdminUser(requestOut);

        return userMapperAdmin.mapToCreateUserAdminResponseDTO(userEntity);
    }
}
