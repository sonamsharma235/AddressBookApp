package com.bridgelabz.AddressBookApp.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bridgelabz.AddressBookApp.dto.ContactDTO;

@Service
public class ContactService {

	private List<ContactDTO> contactList = new ArrayList<>();

	public String addContact(ContactDTO contact) {
		contactList.add(contact);
		return "Contact Added Successfully";
	}

	public List<ContactDTO> getContacts() {
		return contactList;
	}

	public ContactDTO getContactById(int id) {
		return contactList.get(id);
	}

	public String updateContact(int id, ContactDTO contact) {
		contactList.set(id, contact);
		return "Contact Updated Successfully";
	}

	public String deleteContact(int id) {
		contactList.remove(id);
		return "Contact Deleted Successfully";
	}
}