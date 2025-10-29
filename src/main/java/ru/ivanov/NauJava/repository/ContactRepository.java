package ru.ivanov.NauJava.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.ivanov.NauJava.entity.Contact;
import java.util.List;

@RepositoryRestResource(path = "contacts")
public interface ContactRepository extends CrudRepository<Contact, Long> {
    List<Contact> findByFirstNameAndLastName(String firstName, String lastName);

    @Query("SELECT c FROM Contact c JOIN c.company co WHERE co.name = :companyName")
    List<Contact> findByCompanyName(String companyName);
}