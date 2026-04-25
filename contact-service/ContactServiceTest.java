/* 
ContactServiceTest.java
CS-320
Author: Michael Gresh
Date: March 19, 2026
*/

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNull;

public class ContactServiceTest {

    /* Add contact */
    @Test
    public void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("100", "Tony", "Stark", "1234567890", "123 Main Street");

        service.addContact(contact);

        assertNotNull(service.getContact("100"));
        assertEquals("Tony", service.getContact("100").getFirstName());
    }

    /* Attempt contact with duplicate ID */
    @Test
    public void testAddContactWithDuplicateIdFails() {
        ContactService service = new ContactService();
        Contact contact1 = new Contact("100", "Tony", "Stark", "1234567890", "123 Main Street");
        Contact contact2 = new Contact("100", "Pepper", "Potts", "0987654321", "456 Other Avenue");

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact2);
        });
    }

    /* Attempt to delete valid contact */
    @Test
    public void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("100", "Tony", "Stark", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.deleteContact("100");

        assertNull(service.getContact("100"));
    }

    /* Attempt to delete invalid contact */
    @Test
    public void testDeleteNonexistentContactFails() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("999");
        });
    }

    /* Update first name */
    @Test
    public void testUpdateFirstName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("100", "Tony", "Stark", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.updateFirstName("100", "Pepper");

        assertEquals("Pepper", service.getContact("100").getFirstName());
    }

    /* Update last name */
    @Test
    public void testUpdateLastName() {
        ContactService service = new ContactService();
        Contact contact = new Contact("100", "Tony", "Stark", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.updateLastName("100", "Potts");

        assertEquals("Potts", service.getContact("100").getLastName());
    }

    /* Update phone */
    @Test
    public void testUpdatePhone() {
        ContactService service = new ContactService();
        Contact contact = new Contact("100", "Tony", "Stark", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.updatePhone("100", "0987654321");

        assertEquals("0987654321", service.getContact("100").getPhone());
    }

    /* Update address */
    @Test
    public void testUpdateAddress() {
        ContactService service = new ContactService();
        Contact contact = new Contact("100", "Tony", "Stark", "1234567890", "123 Main Street");

        service.addContact(contact);
        service.updateAddress("100", "456 Other Avenue");

        assertEquals("456 Other Avenue", service.getContact("100").getAddress());
    }

    /* Attempt to update invalid contact */
    @Test
    public void testUpdateNonexistentContactFails() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("999", "Steve");
        });
    }
}
