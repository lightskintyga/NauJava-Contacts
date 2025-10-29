package ru.ivanov.NauJava.controller.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.ivanov.NauJava.repository.ContactRepository;

@Controller
@RequestMapping("/web/contacts")
public class ContactWebController {

    @Autowired
    private ContactRepository contactRepository;

    @GetMapping("/list")
    public String listContacts(Model model) {
        model.addAttribute("contacts", contactRepository.findAll());
        return "contactList";
    }
}