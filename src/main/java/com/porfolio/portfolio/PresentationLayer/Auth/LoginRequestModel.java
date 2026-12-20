package com.porfolio.portfolio.PresentationLayer.Auth;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestModel {
    @NotBlank
    private String username;

    @NotBlank
    private String password;


}
