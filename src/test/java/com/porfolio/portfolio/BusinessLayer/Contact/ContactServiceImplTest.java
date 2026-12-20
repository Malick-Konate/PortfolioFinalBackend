package com.porfolio.portfolio.BusinessLayer.Contact;

import com.porfolio.portfolio.DataLayer.Contact.ContactMessage;
import com.porfolio.portfolio.DataLayer.Contact.ContactMessageRepository;
import com.porfolio.portfolio.Exceptions.Exception.ContactMessageNotFoundException;
import com.porfolio.portfolio.PresentationLayer.Contact.ContactRequestModel;
import com.porfolio.portfolio.PresentationLayer.Contact.ContactResponseModel;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContactServiceImplTest {

    @Mock
    private ContactMessageRepository repository;

    @InjectMocks
    private ContactServiceImpl service;

    @Test
    void createMessage_savesEntityWithIdentifierAndDate() {
        ContactRequestModel request =
                new ContactRequestModel("Alex", "alex@example.com", "Hello!");

        service.createMessage(request);

        ArgumentCaptor<ContactMessage> captor = ArgumentCaptor.forClass(ContactMessage.class);
        verify(repository).save(captor.capture());
        ContactMessage saved = captor.getValue();

        assertEquals("Alex", saved.getName());
        assertEquals("alex@example.com", saved.getEmail());
        assertEquals("Hello!", saved.getMessage());
        assertNotNull(saved.getMessageIdentifier());
        assertNotNull(saved.getCreatedAt());
    }

    @Test
    void getAllMessages_returnsMappedMessages() {
        ContactMessage entity = new ContactMessage();
        entity.setMessageIdentifier("id-1");
        entity.setName("Alex");
        entity.setEmail("alex@example.com");
        entity.setMessage("Hello!");
        entity.setCreatedAt(Instant.parse("2026-12-20T10:00:00Z"));
        when(repository.findAllByOrderByCreatedAtDesc()).thenReturn(List.of(entity));

        List<ContactResponseModel> result = service.getAllMessages();

        assertEquals(1, result.size());
        assertEquals("id-1", result.get(0).getMessageIdentifier());
        assertEquals("Alex", result.get(0).getName());
        assertEquals("Hello!", result.get(0).getMessage());
    }

    @Test
    void deleteMessage_whenFound_deletesIt() {
        ContactMessage entity = new ContactMessage();
        when(repository.findByMessageIdentifier("id-1")).thenReturn(entity);

        service.deleteMessage("id-1");

        verify(repository).delete(entity);
    }

    @Test
    void deleteMessage_whenMissing_throwsNotFound() {
        when(repository.findByMessageIdentifier("id-1")).thenReturn(null);

        assertThrows(ContactMessageNotFoundException.class,
                () -> service.deleteMessage("id-1"));

        verify(repository, never()).delete(any());
    }
}