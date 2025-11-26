package ru.ivanov.NauJava;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.DataIntegrityViolationException;
import ru.ivanov.NauJava.entity.Company;
import ru.ivanov.NauJava.entity.Contact;
import ru.ivanov.NauJava.repository.CompanyRepository;
import ru.ivanov.NauJava.repository.ContactRepository;
import ru.ivanov.NauJava.service.CompanyContactService;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CompanyContactServiceTest {

    @Autowired
    private CompanyContactService companyContactService;

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private ContactRepository contactRepository;

    @BeforeEach
    void cleanDb() {
        contactRepository.deleteAll();
        companyRepository.deleteAll();
    }

    @Test
    void testCreateCompanyWithContact_Success() {
        Company company = new Company("SuccessCorp", "Finance", LocalDate.of(2020, 1, 1));
        Contact contact = new Contact("Успешный", "Клиент", "Manager");

        companyContactService.createCompanyWithContact(company, contact);

        assertTrue(companyRepository.findById(company.getId()).isPresent());
        assertTrue(contactRepository.findById(contact.getId()).isPresent());
    }

    @Test
    void testCreateCompanyWithContact_RollbackOnError() {
        Company company = new Company(null, "IT", LocalDate.now()); // Ошибка: name = null
        Contact contact = new Contact("Тест", "Ошибка", "Dev");

        assertThrows(DataIntegrityViolationException.class, () -> {
            companyContactService.createCompanyWithContact(company, contact);
        });

        assertTrue(companyRepository.findAll().iterator().hasNext() == false);
        assertTrue(contactRepository.findAll().iterator().hasNext() == false);
    }
}