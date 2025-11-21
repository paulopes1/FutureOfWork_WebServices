package com.system.user.service.user.port.in;

import com.system.user.dto.user.in.CreateUserDTO;
import com.system.user.dto.user.out.CreateUserResponseDTO;

public interface UserPortIn {
    CreateUserResponseDTO createUser(CreateUserDTO requestBody);

    CreateUserResponseDTO createAdminUser(CreateUserDTO requestBody);
}
