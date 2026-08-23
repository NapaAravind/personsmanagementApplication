package com.example.PersonsManagementApplication.service;


import com.example.PersonsManagementApplication.entity.Person;
import com.example.PersonsManagementApplication.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {

    private final PersonRepository repository;

    public PersonService(PersonRepository repository) {
        this.repository = repository;
    }

    public List<Person> getAllPersons() {
        return repository.findAll();
    }

    public Person getPersonById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Person not found: " + id));
    }

    public Person createPerson(Person person) {
        return repository.save(person);
    }

    public Person updatePerson(Long id, Person person) {

        Person existing = getPersonById(id);

        existing.setFirstName(person.getFirstName());
        existing.setLastName(person.getLastName());
        existing.setEmail(person.getEmail());
        existing.setPhone(person.getPhone());

        return repository.save(existing);
    }

    public void deletePerson(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Person not found: " + id);
        }

        repository.deleteById(id);
    }
}