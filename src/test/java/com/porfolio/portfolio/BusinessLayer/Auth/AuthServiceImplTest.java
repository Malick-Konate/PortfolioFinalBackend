package com.porfolio.portfolio.BusinessLayer.Auth;

import com.porfolio.portfolio.Exceptions.Exception.InvalidCredentialsException;
import com.porfolio.portfolio.PresentationLayer.Auth.LoginRequestModel;
import com.porfolio.portfolio.PresentationLayer.Auth.LoginResponseModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private JwtEncoder jwtEncoder;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private AuthServiceImpl service;

    @BeforeEach
    void setUp() {
        String hash = passwordEncoder.encode("correct-password");
        service = new AuthServiceImpl(passwordEncoder, jwtEncoder, "admin", hash, 60);
    }

    @Test
    void login_withValidCredentials_returnsToken() {
        Jwt jwt = Jwt.withTokenValue("fake-token")
                .header("alg", "HS256")
                .claim("sub", "admin")
                .build();
        when(jwtEncoder.encode(any(JwtEncoderParameters.class))).thenReturn(jwt);

        LoginResponseModel response =
                service.login(new LoginRequestModel("admin", "correct-password"));

        assertEquals("fake-token", response.getToken());
        assertEquals("Bearer", response.getTokenType());
        assertEquals(3600, response.getExpiresInSeconds());

        ArgumentCaptor<JwtEncoderParameters> captor =
                ArgumentCaptor.forClass(JwtEncoderParameters.class);
        verify(jwtEncoder).encode(captor.capture());
        assertEquals("admin", captor.getValue().getClaims().getSubject());
    }

    @Test
    void login_withWrongPassword_throwsInvalidCredentials() {
        assertThrows(InvalidCredentialsException.class,
                () -> service.login(new LoginRequestModel("admin", "wrong-password")));

        verifyNoInteractions(jwtEncoder);
    }

    @Test
    void login_withWrongUsername_throwsInvalidCredentials() {
        assertThrows(InvalidCredentialsException.class,
                () -> service.login(new LoginRequestModel("someone-else", "correct-password")));

        verifyNoInteractions(jwtEncoder);
    }
}