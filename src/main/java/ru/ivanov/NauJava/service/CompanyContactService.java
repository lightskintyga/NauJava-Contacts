package ru.ivanov.NauJava.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.ivanov.NauJava.entity.Company;
import ru.ivanov.NauJava.entity.Contact;
import ru.ivanov.NauJava.repository.CompanyRepository;
import ru.ivanov.NauJava.repository.ContactRepository;

@Service
public class CompanyContactService {

    private final CompanyRepository companyRepository;
    private final ContactRepository contactRepository;

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    public CompanyContactService(CompanyRepository companyRepository,
                                 ContactRepository contactRepository) {
        this.companyRepository = companyRepository;
        this.contactRepository = contactRepository;
    }

    @Transactional
    public void createCompanyWithContact(Company company, Contact contact) {

        companyRepository.save(company);

        contact.setCompany(company);
        contactRepository.save(contact);
    }

    @Transactional
    public void deleteCompanyWithContacts(String companyName) {

    }
}