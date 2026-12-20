package com.porfolio.portfolio.PresentationLayer.Auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponseModel {
    private String token;
    private String tokenType;
    private long expiresInSeconds;
}
