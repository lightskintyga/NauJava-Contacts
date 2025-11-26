package ru.ivanov.NauJava.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "emails")
public class Email {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "address", length = 255)
    private String address;

    @Column(length = 20)
    private String type; // WORK, PERSONAL

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contact_id")
    private Contact contact;

    public Email() {}

    public Email(String address, String type) {
        this.address = address;
        this.type = type;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Contact getContact() { return contact; }
    public void setContact(Contact contact) { this.contact = contact; }

    @Override
    public String toString() {
        return "Email{address='" + address + "', type='" + type + "'}";
    }
}