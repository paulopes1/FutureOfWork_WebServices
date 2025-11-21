package com.system.user.dto.user.in;


import com.system.user.shared.EnumRole;
import com.system.user.shared.annotations.StrongPassword;
import com.system.user.shared.annotations.DomainEmail;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserDTO {

    @NotBlank
    private String username;

    @NotBlank
    @StrongPassword
    private String password;

    @NotBlank
    @DomainEmail
    private String email;

    private EnumRole role;
}
