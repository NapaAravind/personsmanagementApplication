package com.example.PersonsManagementApplication.repository;



import com.example.PersonsManagementApplication.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PersonRepository
        extends JpaRepository<Person, Long> {

    Optional<Person> findByEmail(String email);
}