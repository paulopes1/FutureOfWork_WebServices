package com.system.user.service.user.port.out;

import com.system.user.dto.user.out.CreateUserRequestOutDTO;
import com.system.user.model.UserEntity;

public interface UserPortOut {
    UserEntity createUser(CreateUserRequestOutDTO requestBody);

    UserEntity createAdminUser(CreateUserRequestOutDTO requestBody);

    boolean existsByEmail(String email);

    boolean existsByUsername(String username);

}
