package ru.ivanov.NauJava.repository;

import org.springframework.data.repository.CrudRepository;
import ru.ivanov.NauJava.entity.Phone;

public interface PhoneRepository extends CrudRepository<Phone, Long> {
}