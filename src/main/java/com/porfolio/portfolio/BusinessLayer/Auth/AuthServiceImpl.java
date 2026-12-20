package com.porfolio.portfolio.BusinessLayer.Auth;

import com.porfolio.portfolio.Exceptions.Exception.InvalidCredentialsException;
import com.porfolio.portfolio.PresentationLayer.Auth.LoginRequestModel;
import com.porfolio.portfolio.PresentationLayer.Auth.LoginResponseModel;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class AuthServiceImpl implements AuthService{
    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;
    private final String adminUsername;
    private final String adminPasswordHash;
    private final long expirationMinutes;

    public AuthServiceImpl(PasswordEncoder passwordEncoder,
                           JwtEncoder jwtEncoder,
                           @Value("${app.security.admin-username}") String adminUsername,
                           @Value("${app.security.admin-password-hash}") String adminPasswordHash,
                           @Value("${app.security.jwt-expiration-minutes}") long expirationMinutes) {
        this.passwordEncoder = passwordEncoder;
        this.jwtEncoder = jwtEncoder;
        this.adminUsername = adminUsername;
        this.adminPasswordHash = adminPasswordHash;
        this.expirationMinutes = expirationMinutes;
    }

    public LoginResponseModel login(LoginRequestModel request) {
        // check both before deciding, so the answer doesn't reveal which one was wrong
        boolean usernameOk = adminUsername.equals(request.getUsername());
        boolean passwordOk = passwordEncoder.matches(request.getPassword(), adminPasswordHash);

        if (!usernameOk || !passwordOk) {
            throw new InvalidCredentialsException("Invalid username or password");
        }

        Instant now = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(adminUsername)
                .issuedAt(now)
                .expiresAt(now.plus(expirationMinutes, ChronoUnit.MINUTES))
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();

        String token = jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
        return new LoginResponseModel(token, "Bearer", expirationMinutes * 60);
    }

}
