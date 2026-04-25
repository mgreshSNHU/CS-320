/* 
ContactService.java
CS-320
Author: Michael Gresh
Date: March 19, 2026
*/

import java.util.HashMap;
import java.util.Map;

public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    /* Add Contact */
    public void addContact(Contact contact) {
        if (contact == null) {
            // Null contact check
            throw new IllegalArgumentException("Contact cannot be null");
        }

        if (contacts.containsKey(contact.getContactId())) {
            // Duplicate contact ID check
            throw new IllegalArgumentException("Contact ID must be unique");
        }
        // Success
        contacts.put(contact.getContactId(), contact);
    }

    /* Delete Contact */
    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            // Contact ID not found check
            throw new IllegalArgumentException("Contact ID not found");
        }
        // Success
        contacts.remove(contactId);
    }

    /* Update First Name */
    public void updateFirstName(String contactId, String firstName) {
        Contact contact = getContactById(contactId);
        contact.setFirstName(firstName);
    }

    /* Update Last Name */
    public void updateLastName(String contactId, String lastName) {
        Contact contact = getContactById(contactId);
        contact.setLastName(lastName);
    }

    /* Update Phone */
    public void updatePhone(String contactId, String phone) {
        Contact contact = getContactById(contactId);
        contact.setPhone(phone);
    }

    /* Update Address */
    public void updateAddress(String contactId, String address) {
        Contact contact = getContactById(contactId);
        contact.setAddress(address);
    }

    /* Get Contact ID */
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    /* Get Contact by ID */
    private Contact getContactById(String contactId) {
        Contact contact = contacts.get(contactId);

        if (contact == null) {
            // Contact ID not found check
            throw new IllegalArgumentException("Contact ID not found");
        }

        return contact;
    }
}
