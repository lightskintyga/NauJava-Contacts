package ru.ivanov.NauJava.repository;

import org.springframework.data.repository.CrudRepository;
import ru.ivanov.NauJava.entity.Company;

public interface CompanyRepository extends CrudRepository<Company, Long> {
}