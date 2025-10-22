package ru.ivanov.NauJava.repository;

import org.springframework.data.repository.CrudRepository;
import ru.ivanov.NauJava.entity.Address;

public interface AddressRepository extends CrudRepository<Address, Long> {
}