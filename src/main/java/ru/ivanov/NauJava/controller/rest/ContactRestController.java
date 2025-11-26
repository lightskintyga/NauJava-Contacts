package ru.ivanov.NauJava.controller.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.ivanov.NauJava.dto.ContactDto;
import ru.ivanov.NauJava.mapper.ContactMapper;
import ru.ivanov.NauJava.repository.ContactRepository;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactRestController {

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private ContactMapper contactMapper;

    @GetMapping("/search")
    public List<ContactDto> findByName(
            @RequestParam String firstName,
            @RequestParam String lastName) {
        return contactRepository.findByFirstNameAndLastName(firstName, lastName)
                .stream()
                .map(contactMapper::toDto)
                .toList();
    }

    @GetMapping("/by-company")
    public List<ContactDto> findByCompany(@RequestParam String companyName) {
        return contactRepository.findByCompanyName(companyName)
                .stream()
                .map(contactMapper::toDto)
                .toList();
    }
}