package com.addressbook.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.addressbook.app.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
	
	List<Contact> findByCity(String city);
    List<Contact> findByState(String state);
    List<Contact> findByFirstName(String firstName);
}