package ru.ivanov.NauJava.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "phones")
public class Phone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "number", length = 20)
    private String number;

    @Column(length = 20)
    private String type; // MOBILE, WORK, HOME

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contact_id")
    private Contact contact;

    public Phone() {}

    public Phone(String number, String type) {
        this.number = number;
        this.type = type;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Contact getContact() { return contact; }
    public void setContact(Contact contact) { this.contact = contact; }

    @Override
    public String toString() {
        return "Phone{number='" + number + "', type='" + type + "'}";
    }
}