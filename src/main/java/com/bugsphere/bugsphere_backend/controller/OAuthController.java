package com.bugsphere.bugsphere_backend.controller;

import com.bugsphere.bugsphere_backend.dto.LoginResponse;
import com.bugsphere.bugsphere_backend.entity.User;
import com.bugsphere.bugsphere_backend.repository.UserRepository;
import com.bugsphere.bugsphere_backend.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class OAuthController {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    @GetMapping("/google-success")
    public LoginResponse googleSuccess(@AuthenticationPrincipal OidcUser oidcUser) {

        String email = oidcUser.getEmail();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(user.getEmail());

        return LoginResponse.builder()
                .token(token)
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
    }
}