package ru.ivanov.NauJava.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.ivanov.NauJava.entity.Contact;
import java.util.List;

@Component
public class ContactRepository implements CrudRepository<Contact, Long> {

    private final List<Contact> contactContainer;

    @Autowired
    public ContactRepository(List<Contact> contactContainer) {
        this.contactContainer = contactContainer;
    }

    @Override
    public void create(Contact contact) {
        contactContainer.add(contact);
    }

    @Override
    public Contact read(Long id) {
        return contactContainer.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void update(Contact contact) {
        delete(contact.getId());
        contactContainer.add(contact);
    }

    @Override
    public void delete(Long id) {
        contactContainer.removeIf(c -> c.getId().equals(id));
    }

    public List<Contact> findAll() {
        return contactContainer;
    }
}