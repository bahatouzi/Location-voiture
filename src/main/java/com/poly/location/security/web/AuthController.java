package com.poly.location.security.web;

import com.poly.location.security.jwt.JwtService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

// DTOs
record AuthRequest(String username, String password) {}
record AuthResponse(String token) {}

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {

        // 1) Authentifier username / password
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                request.username(),
                request.password()
        );
        authenticationManager.authenticate(authentication);

        // 2) Charger les infos utilisateur
        UserDetails userDetails =
                userDetailsService.loadUserByUsername(request.username());

        // 3) Générer le token JWT
        String token = jwtService.generateToken(userDetails);

        // 4) Retourner le token
        return new AuthResponse(token);
    }
}
