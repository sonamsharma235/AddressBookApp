package com.bridgelabz.AddressBookApp.interfaces;

import java.util.List;
import com.bridgelabz.AddressBookApp.dto.ContactDTO;
import com.bridgelabz.AddressBookApp.entities.ContactEntity;

public interface IContactService {

	ContactEntity addContact(ContactDTO dto);

	List<ContactEntity> getAllContacts();

	ContactEntity getContactById(Long id);

	ContactEntity updateContact(Long id, ContactDTO dto);

	void deleteContact(Long id);
}