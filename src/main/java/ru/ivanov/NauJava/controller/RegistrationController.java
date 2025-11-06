package ru.ivanov.NauJava.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import ru.ivanov.NauJava.entity.AppUser;
import ru.ivanov.NauJava.service.AppUserService;

@Controller
public class RegistrationController {

    @Autowired
    private AppUserService userService;

    @GetMapping("/registration")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new AppUser());
        return "registration";
    }

    @PostMapping("/registration")
    public String registerUser(AppUser user, Model model) {
        if (userService.findByUsername(user.getUsername()) != null) {
            model.addAttribute("error", "Пользователь уже существует");
            model.addAttribute("user", user);
            return "registration";
        }
        user.setRole("ROLE_USER");
        userService.saveUser(user);
        return "redirect:/login";
    }
}