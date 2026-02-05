package com.contact.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.contact.binding.ContactForm;
import com.contact.service.ContactService;

@RestController
public class ContactRestController {

	@Autowired
	private ContactService service;

	@PostMapping("/save")
	public String saveContact(@RequestBody ContactForm form) {
		return service.saveContact(form);
	}

	@GetMapping("/contacts")
	public List<ContactForm> viewAllContact() {
		System.out.println("ViewAllContact() method called");
		return service.viewContact();

	}

	@GetMapping("/edit/{contactId}")
	public ContactForm editContact(@PathVariable("contactId") Integer contactId) {
		return service.editContact(contactId);
	}

	@DeleteMapping("/delete/{contactId}")
	public List<ContactForm> deleteContact(@PathVariable("contactId") Integer contactId) {
		return service.deleteContact(contactId);
	}

}
