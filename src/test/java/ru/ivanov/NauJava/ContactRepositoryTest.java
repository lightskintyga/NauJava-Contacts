package ru.ivanov.NauJava;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import ru.ivanov.NauJava.entity.Company;
import ru.ivanov.NauJava.entity.Contact;
import ru.ivanov.NauJava.repository.ContactRepository;
import ru.ivanov.NauJava.repository.CompanyRepository;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ContactRepositoryTest {

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @Test
    void testFindByFirstNameAndLastName() {
        Company company = new Company("TechCorp", "IT", LocalDate.of(2000, 1, 1));
        companyRepository.save(company);

        Contact contact = new Contact("Иван", "Петров", "Developer");
        contact.setCompany(company);
        contactRepository.save(contact);

        List<Contact> found = contactRepository.findByFirstNameAndLastName("Иван", "Петров");

        assertEquals(1, found.size());
        assertEquals("Иван", found.get(0).getFirstName());
    }

    @Test
    void testFindByCompanyName() {
        Company company = new Company("Google", "IT", LocalDate.of(1998, 9, 4));
        companyRepository.save(company);

        Contact contact1 = new Contact("John", "Doe", "Engineer");
        contact1.setCompany(company);
        contactRepository.save(contact1);

        Contact contact2 = new Contact("Jane", "Smith", "Manager");
        contact2.setCompany(company);
        contactRepository.save(contact2);

        List<Contact> found = contactRepository.findByCompanyName("Google");

        assertEquals(2, found.size());
    }
}