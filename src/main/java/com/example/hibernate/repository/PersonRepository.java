package com.example.hibernate.repository;

import com.example.hibernate.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    // 1. Поиск по городу (точное совпадение)
    List<Person> findByCity(String city);

    // 2. Люди младше указанного возраста, отсортированные по возрастанию
    List<Person> findByAgeLessThanOrderByAgeAsc(Integer age);

    // 3. Поиск по имени и фамилии (возвращает Optional)
    Optional<Person> findByNameAndSurname(String name, String surname);

    // Дополнительно: поиск по части имени (регистронезависимый)
    List<Person> findByNameIgnoreCaseContaining(String name);
}
