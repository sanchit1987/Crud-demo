package com.example.demo.service;

import com.example.demo.model.Person;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class PersonServiceTest {

    @Autowired
    private PersonService service;

    @Test
    void testSavePerson() {
        Person person = new Person();
        person.setName("Alice");
        person.setEmail("alice@example.com");

        Person saved = service.save(person);

        assertNotNull(saved.getId());
        assertEquals("Alice", saved.getName());
    }
}
