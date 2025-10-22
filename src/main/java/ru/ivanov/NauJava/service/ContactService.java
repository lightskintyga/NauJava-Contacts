package ru.ivanov.NauJava.service;

import ru.ivanov.NauJava.entity.Contact;
import java.util.List;

public interface ContactService {
    void addContact(String firstName, String lastName, String position);
    Contact findById(Long id);
    void deleteById(Long id);
    void updateContact(Long id, String firstName, String lastName, String position);
    List<Contact> getAllContacts();
}