package ru.ivanov.NauJava.console;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.ivanov.NauJava.service.ContactService;

@Component
public class CommandProcessor {
    private final ContactService contactService;

    @Autowired
    public CommandProcessor(ContactService contactService) {
        this.contactService = contactService;
    }

    public void processCommand(String input) {
        String[] cmd = input.split(" ");
        switch (cmd[0]) {
            case "add" -> {
                contactService.addContact(Long.valueOf(cmd[1]), cmd[2], cmd[3], cmd[4]);
                System.out.println("Контакт добавлен.");
            }
            case "list" -> contactService.getAllContacts().forEach(System.out::println);
            case "get" -> System.out.println(contactService.findById(Long.valueOf(cmd[1])));
            case "delete" -> {
                contactService.deleteById(Long.valueOf(cmd[1]));
                System.out.println("Контакт удалён.");
            }
            case "update" -> {
                contactService.updateContact(Long.valueOf(cmd[1]), cmd[2], cmd[3], cmd[4]);
                System.out.println("Контакт обновлён.");
            }
            default -> System.out.println("Неизвестная команда.");
        }
    }
}