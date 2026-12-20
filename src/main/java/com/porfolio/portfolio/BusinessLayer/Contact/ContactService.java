package com.porfolio.portfolio.BusinessLayer.Contact;

import com.porfolio.portfolio.PresentationLayer.Contact.ContactRequestModel;
import com.porfolio.portfolio.PresentationLayer.Contact.ContactResponseModel;

import java.util.List;

public interface ContactService {

    void createMessage(ContactRequestModel requestModel);

    List<ContactResponseModel> getAllMessages();

    void deleteMessage(String messageIdentifier);
}