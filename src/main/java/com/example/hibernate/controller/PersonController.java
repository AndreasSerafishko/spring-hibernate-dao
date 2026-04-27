package com.example.hibernate.controller;

import com.example.hibernate.entity.Person;
import com.example.hibernate.repository.PersonRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository personRepository;

    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    // === CRUD операции (бесплатно от JpaRepository) ===

    @GetMapping
    public List<Person> getAllPersons() {
        return personRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Person> getPersonById(@PathVariable Long id) {
        return personRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Person> createPerson(@RequestBody Person person) {
        Person saved = personRepository.save(person);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Person> updatePerson(@PathVariable Long id, @RequestBody Person personDetails) {
        return personRepository.findById(id)
                .map(person -> {
                    person.setName(personDetails.getName());
                    person.setSurname(personDetails.getSurname());
                    person.setAge(personDetails.getAge());
                    person.setPhoneNumber(personDetails.getPhoneNumber());
                    person.setCity(personDetails.getCity());
                    return ResponseEntity.ok(personRepository.save(person));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable Long id) {
        if (personRepository.existsById(id)) {
            personRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // === Кастомные методы поиска ===

    // 1. Поиск по городу
    @GetMapping("/by-city")
    public ResponseEntity<List<Person>> getPersonsByCity(@RequestParam String city) {
        List<Person> persons = personRepository.findByCity(city);
        return persons.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(persons);
    }

    // 2. Люди младше указанного возраста (сортировка по возрасту ↑)
    @GetMapping("/younger-than")
    public ResponseEntity<List<Person>> getPersonsYoungerThan(@RequestParam Integer age) {
        List<Person> persons = personRepository.findByAgeLessThanOrderByAgeAsc(age);
        return persons.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(persons);
    }

    // 3. Поиск по имени и фамилии (возвращает одного человека или 404)
    @GetMapping("/find")
    public ResponseEntity<Person> findPersonByNameAndSurname(
            @RequestParam String name,
            @RequestParam String surname) {
        return personRepository.findByNameAndSurname(name, surname)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
