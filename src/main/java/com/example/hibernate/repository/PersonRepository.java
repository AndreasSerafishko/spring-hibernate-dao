package com.example.hibernate.repository;

import com.example.hibernate.entity.Person;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PersonRepository {

    @PersistenceContext
    private EntityManager entityManager;

    /**
     * Возвращает список людей из указанного города.
     * Использует JPQL-запрос через EntityManager.
     */
    public List<Person> getPersonsByCity(String city) {
        String jpql = "SELECT p FROM Person p WHERE p.city = :city";
        TypedQuery<Person> query = entityManager.createQuery(jpql, Person.class);
        query.setParameter("city", city);
        return query.getResultList();
    }

    /**
     * Альтернативный вариант: получить всех и отфильтровать в памяти
     * (менее эффективно, но демонстрирует работу с сущностями)
     */
    @SuppressWarnings("unused")
    public List<Person> getPersonsByCityInMemory(String city) {
        return entityManager.createQuery("SELECT p FROM Person p", Person.class)
                .getResultList()
                .stream()
                .filter(person -> city.equalsIgnoreCase(person.getCity()))
                .toList();
    }
}
