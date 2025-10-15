package ru.ivanov.NauJava.service;

import ru.ivanov.NauJava.entity.Contact;
import java.util.List;

public interface ContactService {
    void addContact(Long id, String name, String phone, String email);
    Contact findById(Long id);
    void deleteById(Long id);
    void updateContact(Long id, String name, String phone, String email);
    List<Contact> getAllContacts();
}