package com.bridgelabz.AddressBookApp.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bridgelabz.AddressBookApp.dto.ContactDTO;
import com.bridgelabz.AddressBookApp.services.ContactService;

@RestController
@RequestMapping("/addressbook")
public class AddressController {

    private final ContactService service;

    public AddressController(ContactService service) {
        this.service = service;
    }

    @PostMapping
    public String addContact(@RequestBody ContactDTO contact) {
        return service.addContact(contact);
    }

    @GetMapping
    public List<ContactDTO> getContacts() {
        return service.getContacts();
    }

    @GetMapping("/{id}")
    public ContactDTO getContact(@PathVariable int id) {
        return service.getContactById(id);
    }

    @PutMapping("/{id}")
    public String updateContact(@PathVariable int id,
                                @RequestBody ContactDTO contact) {
        return service.updateContact(id, contact);
    }

    @DeleteMapping("/{id}")
    public String deleteContact(@PathVariable int id) {
        return service.deleteContact(id);
    }
}