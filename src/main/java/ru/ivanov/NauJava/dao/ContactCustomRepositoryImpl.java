package ru.ivanov.NauJava.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ru.ivanov.NauJava.entity.Company;
import ru.ivanov.NauJava.entity.Contact;
import java.util.List;

@Repository
public class ContactCustomRepositoryImpl implements ContactRepositoryCustom {

    private final EntityManager entityManager;

    @Autowired
    public ContactCustomRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Contact> findByFirstNameAndLastName(String firstName, String lastName) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Contact> cq = cb.createQuery(Contact.class);
        Root<Contact> root = cq.from(Contact.class);

        Predicate pred1 = cb.equal(root.get("firstName"), firstName);
        Predicate pred2 = cb.equal(root.get("lastName"), lastName);
        cq.select(root).where(cb.and(pred1, pred2));

        return entityManager.createQuery(cq).getResultList();
    }

    @Override
    public List<Contact> findByCompanyName(String companyName) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Contact> cq = cb.createQuery(Contact.class);
        Root<Contact> root = cq.from(Contact.class);

        Join<Contact, Company> companyJoin = root.join("company", JoinType.INNER);
        Predicate pred = cb.equal(companyJoin.get("name"), companyName);
        cq.select(root).where(pred);

        return entityManager.createQuery(cq).getResultList();
    }
}