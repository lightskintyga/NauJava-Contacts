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
class ContactRepositoryCustomTest {

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @Test
    void testCustomFindByFirstNameAndLastName() {
        Company company = new Company("CustomCorp", "Software", LocalDate.now());
        companyRepository.save(company);

        Contact contact = new Contact("Анна", "Иванова", "QA");
        contact.setCompany(company);
        contactRepository.save(contact);

        List<Contact> found = contactRepository.findByFirstNameAndLastName("Анна", "Иванова");

        assertEquals(1, found.size());
        assertEquals("Анна", found.get(0).getFirstName());
    }

    @Test
    void testCustomFindByCompanyName() {
        Company company = new Company("Microsoft", "Technology", LocalDate.of(1975, 4, 4));
        companyRepository.save(company);

        Contact contact = new Contact("Билл", "Гейтс", "Founder");
        contact.setCompany(company);
        contactRepository.save(contact);

        List<Contact> found = contactRepository.findByCompanyName("Microsoft");

        assertEquals(1, found.size());
        assertEquals("Билл", found.get(0).getFirstName());
    }
}