package com.porfolio.portfolio.DataLayer.Contact;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContactMessageRepository extends JpaRepository<ContactMessage, Long> {

    ContactMessage findByMessageIdentifier(String messageIdentifier);

    List<ContactMessage> findAllByOrderByCreatedAtDesc();
}