package com.porfolio.portfolio.BusinessLayer.Contact;

import com.porfolio.portfolio.DataLayer.Contact.ContactMessage;
import com.porfolio.portfolio.DataLayer.Contact.ContactMessageRepository;
import com.porfolio.portfolio.Exceptions.Exception.ContactMessageNotFoundException;
import com.porfolio.portfolio.PresentationLayer.Contact.ContactRequestModel;
import com.porfolio.portfolio.PresentationLayer.Contact.ContactResponseModel;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class ContactServiceImpl implements ContactService {

    private final ContactMessageRepository repository;

    public ContactServiceImpl(ContactMessageRepository repository) {
        this.repository = repository;
    }

    @Override
    public void createMessage(ContactRequestModel requestModel) {
        ContactMessage entity = new ContactMessage();
        entity.setMessageIdentifier(UUID.randomUUID().toString());
        entity.setName(requestModel.getName());
        entity.setEmail(requestModel.getEmail());
        entity.setMessage(requestModel.getMessage());
        entity.setCreatedAt(Instant.now());
        repository.save(entity);
    }

    @Override
    public List<ContactResponseModel> getAllMessages() {
        return repository.findAllByOrderByCreatedAtDesc().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public void deleteMessage(String messageIdentifier) {
        ContactMessage found = repository.findByMessageIdentifier(messageIdentifier);
        if (found == null)
            throw new ContactMessageNotFoundException("the message is not found: " + messageIdentifier);
        repository.delete(found);
    }

    private ContactResponseModel toResponse(ContactMessage entity) {
        return new ContactResponseModel(
                entity.getMessageIdentifier(),
                entity.getName(),
                entity.getEmail(),
                entity.getMessage(),
                entity.getCreatedAt());
    }
}