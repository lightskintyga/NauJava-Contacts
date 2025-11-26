package ru.ivanov.NauJava.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.ivanov.NauJava.entity.Email;

@RepositoryRestResource(path = "emails")
public interface EmailRepository extends CrudRepository<Email, Long> {
}