package ru.ivanov.NauJava.mapper;

import org.mapstruct.*;
import ru.ivanov.NauJava.dto.ContactDto;
import ru.ivanov.NauJava.dto.CompanySummaryDto;
import ru.ivanov.NauJava.entity.Contact;
import ru.ivanov.NauJava.entity.Company;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ContactMapper {

    @Mapping(target = "company", source = "company")
    ContactDto toDto(Contact contact);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    CompanySummaryDto toSummaryDto(Company company);
}