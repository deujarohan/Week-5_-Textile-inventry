package com.textile.api;

import com.textile.api.dto.ApiDtos.LoginRequest;
import com.textile.api.dto.ApiDtos.LoginResponse;
import com.textile.security.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwt;
    @PostMapping("/login")
    LoginResponse login(@Valid @RequestBody LoginRequest request) {
        UserDetails user = (UserDetails) authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())).getPrincipal();
        return new LoginResponse(jwt.generate(user), "Bearer", jwt.expiresInSeconds());
    }
}
