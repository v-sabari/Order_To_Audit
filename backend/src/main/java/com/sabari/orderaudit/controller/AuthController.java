package com.sabari.orderaudit.controller;

import com.sabari.orderaudit.dto.LoginRequest;
import com.sabari.orderaudit.dto.LoginResponse;
import com.sabari.orderaudit.entity.AppUser;
import com.sabari.orderaudit.repository.AppUserRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AppUserRepository repository;
    private final PasswordEncoder encoder;
    private final JwtEncoder jwtEncoder;
    public AuthController(AppUserRepository repository, PasswordEncoder encoder, JwtEncoder jwtEncoder) {
       this.repository=repository;
       this.encoder=encoder;
       this.jwtEncoder=jwtEncoder;
    }
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request){
        System.out.println("LOGIN CONTROLLER CALLED");
        AppUser user = repository.findByUsername(request.username())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));

        if (!user.isActive() || !encoder.matches(request.password(), user.getPasswordHash())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }

        Instant now = Instant.now();                        // the current moment
        JwtClaimsSet claims = JwtClaimsSet.builder()        // start listing the facts
                .subject(user.getUsername())                // sub: who
                .issuedAt(now)                              // iat: when it was made
                .expiresAt(now.plus(8, ChronoUnit.HOURS))                            // exp: now plus 8 hours (look up Instant.plus and ChronoUnit.HOURS)
                .claim("roles", List.of(user.getRole()))                    // a List containing the user's role (look up List.of)
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();   // the seal type
        String token = jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
        return new LoginResponse(token);
    }
}
