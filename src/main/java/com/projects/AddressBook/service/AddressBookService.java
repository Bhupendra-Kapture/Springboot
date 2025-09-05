package com.projects.AddressBook.service;

import com.projects.AddressBook.model.Contact;
import com.projects.AddressBook.utils.FileHandler;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AddressBookService {
    private final int MAX_CONTACTS = 100;
    private List<Contact> contacts = new ArrayList<>();

    public List<Contact> getAll() {
        return contacts;
    }

    public void addContact(Contact c) {
        if (contacts.size() < MAX_CONTACTS) {
            contacts.add(c);
        }
    }

    public void removeContact(int index) {
        if (index >= 0 && index < contacts.size()) {
            contacts.remove(index);
        }
    }

    public Contact getContact(int index) {
        return (index >= 0 && index < contacts.size()) ? contacts.get(index) : null;
    }

    public void updateContact(int index, Contact updated) {
        if (index >= 0 && index < contacts.size()) {
            contacts.set(index, updated);
        }
    }

    public List<Contact> search(String keyword) {
        keyword = keyword.toLowerCase();
        List<Contact> result = new ArrayList<>();
        for (Contact c : contacts) {
            if (c.getFirstName().toLowerCase().contains(keyword)
                    || c.getLastName().toLowerCase().contains(keyword)
                    || c.getPhone().contains(keyword)
                    || c.getEmail().toLowerCase().contains(keyword)) {
                result.add(c);
            }
        }
        return result;
    }

    public void sortByLastName() {
        contacts.sort(Comparator.comparing(Contact::getLastName));
    }
    public void sortByFirstName() {
        contacts.sort(Comparator.comparing(Contact::getFirstName));
    }
    public void sortByPhone() {
        contacts.sort(Comparator.comparing(Contact::getPhone));
    }
    public void sortByAddress() {
        contacts.sort(Comparator.comparing(Contact::getAddress));
    }
    public void sortByEmails() {
        contacts.sort(Comparator.comparing(Contact::getEmail));
    }

    public void loadFromFile(String path) {
        this.contacts = FileHandler.readContacts(path);
    }

    public void saveToFile(String path) {
        FileHandler.writeContacts(path, contacts);
    }
}
