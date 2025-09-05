package com.projects.AddressBook.utils;

import com.projects.AddressBook.model.Contact;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    public static List<Contact> readContacts(String filename) {
        List<Contact> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] tokens = line.split(",");
                if (tokens.length == 5) {
                    list.add(new Contact(tokens[0], tokens[1], tokens[2], tokens[3], tokens[4]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void writeContacts(String filename, List<Contact> contacts) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
            for (Contact c : contacts) {
                bw.write(String.join(",", c.getFirstName(), c.getLastName(),
                        c.getPhone(), c.getAddress(), c.getEmail()));
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
