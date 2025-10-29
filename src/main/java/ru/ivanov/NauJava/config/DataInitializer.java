package ru.ivanov.NauJava.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import ru.ivanov.NauJava.entity.*;
import ru.ivanov.NauJava.repository.*;
import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Autowired private CompanyRepository companyRepository;
    @Autowired private ContactRepository contactRepository;

    @PostConstruct
    public void init() {
        contactRepository.deleteAll();
        companyRepository.deleteAll();

        Company google = new Company("Google LLC", "IT", LocalDate.of(1998, 9, 4));
        google = companyRepository.save(google);

        Contact john = new Contact("John", "Doe", "Engineer");
        john.setCompany(google);
        contactRepository.save(john);

        Contact jane = new Contact("Jane", "Smith", "Manager");
        jane.setCompany(google);
        contactRepository.save(jane);

        System.out.println("Demo data: 1 company, 2 contacts");
    }
}