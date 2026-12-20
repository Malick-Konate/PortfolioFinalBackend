package com.porfolio.portfolio.PresentationLayer.Contact;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ContactResponseModel {
    private String messageIdentifier;
    private String name;
    private String email;
    private String message;
    private Instant createdAt;
}