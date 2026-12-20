package com.porfolio.portfolio.DataLayer.Contact;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "contact_message")
@Getter
@Setter
public class ContactMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String messageIdentifier;

    @Column(name = "name")
    private String name;

    @Column(name = "email")
    private String email;

    @Column(length = 2000, name = "message")
    private String message;

    private Instant createdAt;
}