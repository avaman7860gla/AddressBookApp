package com.addressbook.app.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.addressbook.app.model.Contact;
import com.addressbook.app.service.ContactService;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    @Autowired
    private ContactService service;

    @PostMapping
    public Contact addContact(@RequestBody Contact contact) {
        return service.addContact(contact);
    }

    @GetMapping
    public List<Contact> getAll() {
        return service.getAllContacts();
    }

    @PutMapping("/{id}")
    public Contact update(@PathVariable Long id, @RequestBody Contact contact) {
        return service.updateContact(id, contact);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteContact(id);
    }

    @GetMapping("/city/{city}")
    public List<Contact> searchByCity(@PathVariable String city) {
        return service.searchByCity(city);
    }

    @GetMapping("/count/city")
    public Map<String, Long> countByCity() {
        return service.countByCity();
    }

    @GetMapping("/sort/name")
    public List<Contact> sortByName() {
        return service.sortByName();
    }

    @GetMapping("/sort/city")
    public List<Contact> sortByCity() {
        return service.sortByCity();
    }
}