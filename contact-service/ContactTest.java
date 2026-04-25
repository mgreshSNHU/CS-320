/* 
ContactTest.java
CS-320
Author: Michael Gresh
Date: March 19, 2026
*/

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContactTest {

    /* Valid contact creation */
    @Test
    public void testValidContactCreation() {
        Contact contact = new Contact("100", "Tony", "Stark", "1234567890", "123 Main Street");

        assertEquals("100", contact.getContactId());
        assertEquals("Tony", contact.getFirstName());
        assertEquals("Stark", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    /* Null contact ID */
    @Test
    public void testContactIdCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Tony", "Stark", "1234567890", "123 Main Street");
        });
    }

    /* Invalid contact ID */
    @Test
    public void testContactIdCannotBeLongerThan10() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "Tony", "Stark", "1234567890", "123 Main Street");
        });
    }

    /* Null first name */
    @Test
    public void testFirstNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("100", null, "Stark", "1234567890", "123 Main Street");
        });
    }

    /* Invalid first name */
    @Test
    public void testFirstNameCannotBeLongerThan10() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("100", "ABCDEFGHIJK", "Stark", "1234567890", "123 Main Street");
        });
    }

    /* Null last name */
    @Test
    public void testLastNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("100", "Tony", null, "1234567890", "123 Main Street");
        });
    }

    /* Invalid last name */
    @Test
    public void testLastNameCannotBeLongerThan10() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("100", "Tony", "ABCDEFGHIJK", "1234567890", "123 Main Street");
        });
    }

    /* Null phone number */
    @Test
    public void testPhoneCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("100", "Tony", "Stark", null, "123 Main Street");
        });
    }

    /* Invalid phone number */
    @Test
    public void testPhoneMustBeExactly10Digits() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("100", "Tony", "Stark", "12345", "123 Main Street");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("100", "Tony", "Stark", "123456789A", "123 Main Street");
        });
    }

    /* Null address */
    @Test
    public void testAddressCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("100", "Tony", "Stark", "1234567890", null);
        });
    }

    /* Invalid address */
    @Test
    public void testAddressCannotBeLongerThan30() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("100", "Tony", "Stark", "1234567890", "1234567890123456789012345678901");
        });
    }

    /* Update first name */
    @Test
    public void testUpdateFirstName() {
        Contact contact = new Contact("100", "Tony", "Stark", "1234567890", "123 Main Street");
        contact.setFirstName("Pepper");
        assertEquals("Pepper", contact.getFirstName());
    }

    /* Update last name */
    @Test
    public void testUpdateLastName() {
        Contact contact = new Contact("100", "Tony", "Stark", "1234567890", "123 Main Street");
        contact.setLastName("Potts");
        assertEquals("Potts", contact.getLastName());
    }

    /* Update phone number */
    @Test
    public void testUpdatePhone() {
        Contact contact = new Contact("100", "Tony", "Stark", "1234567890", "123 Main Street");
        contact.setPhone("0987654321");
        assertEquals("0987654321", contact.getPhone());
    }

    /* Update address */
    @Test
    public void testUpdateAddress() {
        Contact contact = new Contact("100", "Tony", "Stark", "1234567890", "123 Main Street");
        contact.setAddress("456 Other Avenue");
        assertEquals("456 Other Avenue", contact.getAddress());
    }
}
