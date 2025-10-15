package ru.ivanov.NauJava.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.ivanov.NauJava.dao.ContactRepository;
import ru.ivanov.NauJava.entity.Contact;
import java.util.List;

@Service
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;

    @Autowired
    public ContactServiceImpl(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @Override
    public void addContact(Long id, String name, String phone, String email) {
        Contact contact = new Contact();
        contact.setId(id);
        contact.setName(name);
        contact.setPhone(phone);
        contact.setEmail(email);
        contactRepository.create(contact);
    }

    @Override
    public Contact findById(Long id) {
        return contactRepository.read(id);
    }

    @Override
    public void deleteById(Long id) {
        contactRepository.delete(id);
    }

    @Override
    public void updateContact(Long id, String name, String phone, String email) {
        Contact updated = new Contact();
        updated.setId(id);
        updated.setName(name);
        updated.setPhone(phone);
        updated.setEmail(email);
        contactRepository.update(updated);
    }

    @Override
    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }
}