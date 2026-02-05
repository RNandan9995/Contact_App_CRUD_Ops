package com.contact.service;

import java.util.List;
import org.springframework.stereotype.Service;

import com.contact.binding.ContactForm;

@Service
public interface ContactService {
	
	//To save a contact
	public String saveContact(ContactForm form);
	
	//To view all contact list
	public List<ContactForm> viewContact();
	
	//To edit contact from list
	public ContactForm editContact(Integer cotactId);
	
	//To delete contact form list
	public List<ContactForm> deleteContact(Integer contactId);
	
	
}
