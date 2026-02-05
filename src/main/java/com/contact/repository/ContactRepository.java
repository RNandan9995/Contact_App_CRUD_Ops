package com.contact.repository;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import com.contact.entity.Contact;

public interface ContactRepository extends JpaRepository<Contact, Serializable> {

}
