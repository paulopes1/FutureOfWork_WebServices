package com.system.user.controller.authenticationUser;


import com.system.user.dto.authenticationUser.in.CreateLogin;
import com.system.user.dto.authenticationUser.out.CreateLoginResponse;
import com.system.user.dto.user.in.ErrorTemplate;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/login")
public interface LoginController {

    @Operation(summary = "User Login", description = "Creates a new JWT token for user authentication")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CreateLogin.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request",  content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorTemplate.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorTemplate.class)))
    })
    ResponseEntity<CreateLoginResponse> createUser(@Valid @RequestBody CreateLogin requestBody);
}
