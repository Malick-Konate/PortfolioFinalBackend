package com.porfolio.portfolio.PresentationLayer.Contact;

import com.porfolio.portfolio.BusinessLayer.Contact.ContactService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping
    public ResponseEntity<Void> create(@Valid @RequestBody ContactRequestModel requestModel) {
        contactService.createMessage(requestModel);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<ContactResponseModel>> getAll() {
        return ResponseEntity.ok(contactService.getAllMessages());
    }

    @DeleteMapping("/{messageIdentifier}")
    public ResponseEntity<Void> delete(@PathVariable String messageIdentifier) {
        contactService.deleteMessage(messageIdentifier);
        return ResponseEntity.noContent().build();
    }
}