package com.system.user.service.authenticationUser.port.in;

import com.system.user.dto.authenticationUser.in.CreateLogin;
import com.system.user.dto.authenticationUser.out.CreateLoginResponse;

public interface AuthenticationUserPortIn {

    CreateLoginResponse authenticationUser(CreateLogin createLogin);
}
