package ru.ivanov.NauJava.dto;

import java.util.Objects;

public class ContactDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String position;
    private CompanySummaryDto company;

    public ContactDto() {}

    public ContactDto(Long id, String firstName, String lastName, String position, CompanySummaryDto company) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
        this.company = company;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public CompanySummaryDto getCompany() { return company; }
    public void setCompany(CompanySummaryDto company) { this.company = company; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ContactDto that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}