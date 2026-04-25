/* 
Contact.java
CS-320
Author: Michael Gresh
Date: March 19, 2026
*/

public class Contact {

    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    /* Constructor with validation */
    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        validateContactId(contactId);
        validateFirstName(firstName);
        validateLastName(lastName);
        validatePhone(phone);
        validateAddress(address);

        this.contactId = contactId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
    }

    /* Get Contact ID */
    public String getContactId() {
        return contactId;
    }

    /* Get First Name*/
    public String getFirstName() {
        return firstName;
    }

    /* Set First Name */
    public void setFirstName(String firstName) {
        validateFirstName(firstName);
        this.firstName = firstName;
    }

    /* Get Last Name */
    public String getLastName() {
        return lastName;
    }

    /* Set Last Name */
    public void setLastName(String lastName) {
        validateLastName(lastName);
        this.lastName = lastName;
    }

    /* Get Phone */
    public String getPhone() {
        return phone;
    }

    /* Set Phone */
    public void setPhone(String phone) {
        validatePhone(phone);
        this.phone = phone;
    }

    /* Get Address */
    public String getAddress() {
        return address;
    }

    /* Set Address */
    public void setAddress(String address) {
        validateAddress(address);
        this.address = address;
    }

    /* Validate Contact ID */
    private void validateContactId(String contactId) {
        if (contactId == null || contactId.length() > 10) {
            throw new IllegalArgumentException("Invalid contact ID");
        }
    }

    /* Validate First Name */
    private void validateFirstName(String firstName) {
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid first name");
        }
    }

    /* Validate Last Name */
    private void validateLastName(String lastName) {
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid last name");
        }
    }

    /* Validate Phone */
    private void validatePhone(String phone) {
        if (phone == null || !phone.matches("\\d{10}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }
    }

    /* Validate Address */
    private void validateAddress(String address) {
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid address");
        }
    }
}
