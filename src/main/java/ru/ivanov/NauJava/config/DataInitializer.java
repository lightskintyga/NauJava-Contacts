package ru.ivanov.NauJava.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import ru.ivanov.NauJava.entity.*;
import ru.ivanov.NauJava.repository.*;
import java.time.LocalDate;
import ru.ivanov.NauJava.service.AppUserService;

@Configuration
public class DataInitializer {

    @Autowired private CompanyRepository companyRepository;
    @Autowired private ContactRepository contactRepository;

    @Autowired
    private AppUserService userService;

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

        if (userService.findByUsername("admin") == null) {
            AppUser admin = new AppUser("admin", "admin", "ROLE_ADMIN");
            userService.saveUser(admin);
        }
        if (userService.findByUsername("user") == null) {
            AppUser user = new AppUser("user", "user", "ROLE_USER");
            userService.saveUser(user);
        }

        System.out.println("Demo data: 1 company, 2 contacts");
    }
}