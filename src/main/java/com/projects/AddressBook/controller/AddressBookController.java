package com.projects.AddressBook.controller;

import com.projects.AddressBook.model.Contact;
import com.projects.AddressBook.service.AddressBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/addressbook")
public class AddressBookController {

    @Autowired
    private AddressBookService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("contacts", service.getAll());
        return "addressbook";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("contact", new Contact());
        return "contact-form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Contact contact) {
        service.addContact(contact);
        return "redirect:/addressbook";
    }

    @GetMapping("/edit/{index}")
    public String editForm(@PathVariable int index, Model model) {
        model.addAttribute("contact", service.getContact(index));
        model.addAttribute("index", index);
        return "contact-form";
    }

    @PostMapping("/edit/{index}")
    public String edit(@PathVariable int index, @ModelAttribute Contact contact) {
        service.updateContact(index, contact);
        return "redirect:/addressbook";
    }

    @GetMapping("/remove/{index}")
    public String remove(@PathVariable int index) {
        service.removeContact(index);
        return "redirect:/addressbook";
    }

    @GetMapping("/lsort")
    public String lsort() {
        service.sortByLastName();
        return "redirect:/addressbook";
    }

    @GetMapping("/fsort")
    public String fsort() {
        service.sortByFirstName();
        return "redirect:/addressbook";
    }

    @GetMapping("/psort")
    public String psort() {
        service.sortByPhone();
        return "redirect:/addressbook";
    }
    @GetMapping("/esort")
    public String esort() {
        service.sortByEmails();
        return "redirect:/addressbook";
    }
    @GetMapping("/asort")
    public String asort() {
        service.sortByAddress();
        return "redirect:/addressbook";
    }
    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        List<Contact> result = service.search(keyword);
        model.addAttribute("contacts", result);
        return "addressbook";
    }

    @GetMapping("/load")
    public String load() {
        service.loadFromFile("contacts.csv");
        return "redirect:/addressbook";
    }

    @GetMapping("/save")
    public String save() {
        service.saveToFile("contacts.csv");
        return "redirect:/addressbook";
    }
}
