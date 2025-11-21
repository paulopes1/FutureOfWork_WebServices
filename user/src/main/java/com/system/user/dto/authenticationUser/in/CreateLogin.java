package com.system.user.dto.authenticationUser.in;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateLogin {

    @NotBlank
    private String username;

    @NotBlank
    private String password;
}
