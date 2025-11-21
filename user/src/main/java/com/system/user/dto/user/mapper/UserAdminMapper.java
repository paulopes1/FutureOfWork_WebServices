package com.system.user.dto.user.mapper;


import com.system.user.dto.user.in.CreateUserDTO;
import com.system.user.dto.user.out.CreateUserRequestOutDTO;
import com.system.user.dto.user.out.CreateUserResponseDTO;
import com.system.user.model.UserEntity;
import com.system.user.shared.EnumRole;
import org.springframework.stereotype.Component;

@Component
public class UserAdminMapper {

    private UserAdminMapper(){
    }

    public static CreateUserResponseDTO mapToCreateUserAdminResponseDTO(UserEntity userEntity){
        return CreateUserResponseDTO.builder()
                .id(userEntity.getId())
                .username(userEntity.getUsername())
                .email(userEntity.getEmail())
                .password(userEntity.getPassword())
                .role(EnumRole.ADMIN)
                .createdAt(userEntity.getCreatedAt())
                .build();
    }

    public static CreateUserRequestOutDTO mapToCreateUserAdminRequestOutDTO(CreateUserDTO requestBody) {
        return CreateUserRequestOutDTO.builder()
                .username(requestBody.getUsername())
                .email(requestBody.getEmail())
                .password(requestBody.getPassword())
                .build();
    }
}
