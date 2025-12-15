package com.clawyn.demomeal.api.controllers;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import com.clawyn.demomeal.api.models.security.dtos.UserSessionDTO;
import com.clawyn.demomeal.api.models.security.dtos.UserTokenDTO;
import com.clawyn.demomeal.api.models.security.forms.LoginForm;
import com.clawyn.demomeal.api.models.security.forms.RegisterForm;
import com.clawyn.demomeal.bll.AuthService;
import com.clawyn.demomeal.dl.entities.User;
import com.clawyn.demomeal.il.utils.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtUtil jwtUtil;

    @Operation(summary = "Registers a new user")
    @PreAuthorize("isAnonymous()")
    @PostMapping("/register")
    public ResponseEntity<Void> register(
            @Valid @RequestBody() RegisterForm form
    ) {
        authService.register(form.toUser());
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Logins any already registered user")
    @PreAuthorize("isAnonymous()")
    @PostMapping("/login")
    public ResponseEntity<UserTokenDTO> login(
            @Valid @RequestBody LoginForm form
    ) {
        User user = authService.login(form.email(), form.password());
        UserSessionDTO sessionDTO = UserSessionDTO.fromUser(user);
        String token = jwtUtil.generateToken(user);
        UserTokenDTO userTokenDTO = new UserTokenDTO(sessionDTO, token);
        return ResponseEntity.ok(userTokenDTO);
    }
}

