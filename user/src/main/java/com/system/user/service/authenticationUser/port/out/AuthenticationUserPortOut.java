package com.system.user.service.authenticationUser.port.out;

import com.system.user.dto.authenticationUser.out.CreateLoginUserOut;
import com.system.user.model.UserEntity;

public interface AuthenticationUserPortOut {

    UserEntity createLoginUser(CreateLoginUserOut request);

}
