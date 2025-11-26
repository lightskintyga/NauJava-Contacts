package ru.ivanov.NauJava.dao;

import ru.ivanov.NauJava.entity.Contact;
import java.util.List;

public interface ContactRepositoryCustom {
    List<Contact> findByFirstNameAndLastName(String firstName, String lastName);
    List<Contact> findByCompanyName(String companyName);
}