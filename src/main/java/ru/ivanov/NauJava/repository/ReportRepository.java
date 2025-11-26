package ru.ivanov.NauJava.repository;

import org.springframework.data.repository.CrudRepository;
import ru.ivanov.NauJava.entity.Report;

public interface ReportRepository extends CrudRepository<Report, Long> {
}