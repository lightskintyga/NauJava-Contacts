package ru.ivanov.NauJava.repository;

import org.springframework.data.repository.CrudRepository;
import ru.ivanov.NauJava.entity.Email;

public interface EmailRepository extends CrudRepository<Email, Long> {
}