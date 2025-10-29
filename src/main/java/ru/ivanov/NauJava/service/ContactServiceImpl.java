package ru.ivanov.NauJava.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.ivanov.NauJava.entity.Contact;
import ru.ivanov.NauJava.repository.ContactRepository;

import java.util.List;

@Service
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;

    @Autowired
    public ContactServiceImpl(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    @Override
    public void addContact(String firstName, String lastName, String position) {
        Contact contact = new Contact(firstName, lastName, position);
        contactRepository.save(contact);
    }

    @Override
    public Contact findById(Long id) {
        return contactRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        contactRepository.deleteById(id);
    }

    @Override
    public void updateContact(Long id, String firstName, String lastName, String position) {
        Contact existing = contactRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setFirstName(firstName);
            existing.setLastName(lastName);
            existing.setPosition(position);
            contactRepository.save(existing);
        }
    }

    @Override
    public List<Contact> getAllContacts() {
        return (List<Contact>) contactRepository.findAll();
    }
}