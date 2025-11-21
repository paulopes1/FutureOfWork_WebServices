package com.system.user.controller.user;

import com.system.user.dto.user.in.CreateUserDTO;
import com.system.user.dto.user.in.ErrorTemplate;
import com.system.user.dto.user.out.CreateUserResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RequestMapping("/user")
public interface UserController {


    @Operation(summary = "Create a new toner", description = "Creates a new toner in the inventory system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CreateUserResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request",  content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorTemplate.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorTemplate.class)))
    })
    ResponseEntity<CreateUserResponseDTO> createUser(@Valid @RequestBody CreateUserDTO requestBody);


    @Operation(summary = "Create a new toner", description = "Creates a new toner in the inventory system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Created", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CreateUserResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Bad Request",  content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorTemplate.class))),
            @ApiResponse(responseCode = "500", description = "Internal Server Error", content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErrorTemplate.class)))
    })
    ResponseEntity<CreateUserResponseDTO> createUserAdmin(@Valid @RequestBody CreateUserDTO requestBody);

}
