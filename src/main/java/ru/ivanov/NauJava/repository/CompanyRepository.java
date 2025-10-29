package ru.ivanov.NauJava.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import ru.ivanov.NauJava.entity.Company;

@RepositoryRestResource(path = "companies")
public interface CompanyRepository extends CrudRepository<Company, Long> {
}