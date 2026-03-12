package com.addressbook.app.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.addressbook.app.model.Contact;
import com.addressbook.app.repository.ContactRepository;

@Service
public class ContactService {

    @Autowired
    private ContactRepository repository;

    // UC2
    public Contact addContact(Contact contact) {

        List<Contact> existing = repository.findByFirstName(contact.getFirstName());

        if (!existing.isEmpty()) {
            throw new RuntimeException("Duplicate Contact");
        }

        return repository.save(contact);
    }

    // UC3
    public Contact updateContact(Long id, Contact updated) {

        Contact contact = repository.findById(id).orElseThrow();

        contact.setFirstName(updated.getFirstName());
        contact.setLastName(updated.getLastName());
        contact.setCity(updated.getCity());
        contact.setState(updated.getState());
        contact.setPhone(updated.getPhone());

        return repository.save(contact);
    }

    // UC4
    public void deleteContact(Long id) {
        repository.deleteById(id);
    }

    // UC5
    public List<Contact> getAllContacts() {
        return repository.findAll();
    }

    // UC8
    public List<Contact> searchByCity(String city) {
        return repository.findByCity(city);
    }

    public List<Contact> searchByState(String state) {
        return repository.findByState(state);
    }

    // UC9
    public Map<String, List<Contact>> groupByCity() {
        return repository.findAll().stream()
                .collect(Collectors.groupingBy(Contact::getCity));
    }

    // UC10
    public Map<String, Long> countByCity() {
        return repository.findAll().stream()
                .collect(Collectors.groupingBy(Contact::getCity, Collectors.counting()));
    }

    // UC11
    public List<Contact> sortByName() {
        return repository.findAll().stream()
                .sorted(Comparator.comparing(Contact::getFirstName))
                .toList();
    }

    // UC12
    public List<Contact> sortByCity() {
        return repository.findAll().stream()
                .sorted(Comparator.comparing(Contact::getCity))
                .toList();
    }
}