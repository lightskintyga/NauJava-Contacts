package ru.ivanov.NauJava.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.ivanov.NauJava.entity.Phone;

@RepositoryRestResource(path = "phones")
public interface PhoneRepository extends CrudRepository<Phone, Long> {
}