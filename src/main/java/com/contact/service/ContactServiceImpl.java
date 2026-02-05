package com.contact.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.contact.binding.ContactForm;
import com.contact.entity.Contact;
import com.contact.repository.ContactRepository;

@Service
public class ContactServiceImpl implements ContactService {

	@Autowired
	private ContactRepository contactRepo;

	@Override
	public String saveContact(ContactForm form) {
		// We have received from binding object as parameter
		// Repository save method expecting entity object
		// So copy the data from binding object to entity object
		Contact entity = new Contact();
		BeanUtils.copyProperties(form, entity);
		entity.setActiveSw("Y");
		entity = contactRepo.save(entity);
		if (entity.getContactId() != null) {
			return "Contact Saved Successfully..!!!";
		}
		return "Contact failed to save..!!!";
	}

	@Override
	public List<ContactForm> viewContact() {

		List<ContactForm> dataList = new ArrayList<>();
		List<Contact> findAll = contactRepo.findAll();
		for (Contact entity : findAll) {
			ContactForm form = new ContactForm();
			BeanUtils.copyProperties(entity, form);
			dataList.add(form);
		}
		return dataList;
	}

	@Override
	public ContactForm editContact(Integer cotactId) {
		Optional<Contact> findById = contactRepo.findById(cotactId);
		if(findById.isPresent()) {
			Contact entity = findById.get();
			ContactForm form = new ContactForm();
			BeanUtils.copyProperties(entity, form);
			return form;
		}
		return null;
	}

	@Override
	public List<ContactForm> deleteContact(Integer contactId) {
		// Hard delete ==> Data will delete from DB permanently
		contactRepo.deleteById(contactId);
		return viewContact();
		
		//Soft delete ==> Data will not show on display but data available in DB
		
	}

}
