import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class ContactServiceTest {
    private ContactService service;
    private Contact        sampleContact;
    @BeforeEach
    public void setUp() {
        service       = new ContactService();
        sampleContact = new Contact("ID01", "John", "Doe", "1234567890", "123 Main St");
        service.addContact(sampleContact);
    }
    // ---------------------------------------------------------------
    // addContact requirements
    // ---------------------------------------------------------------
    @Test
    public void testAddContactSuccess() {
        Contact c = new Contact("ID02", "Jane", "Smith", "0987654321", "456 Oak Ave");
        service.addContact(c);
        assertEquals("Jane", service.getContact("ID02").getFirstName());
    }
    @Test
    public void testAddContactDuplicateIdThrows() {
        Contact duplicate = new Contact("ID01", "Alice", "Jones", "1112223333", "789 Pine Rd");
        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
    }
    @Test
    public void testAddNullContactThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }
    // ---------------------------------------------------------------
    // deleteContact requirements
    // ---------------------------------------------------------------
    @Test
    public void testDeleteContactSuccess() {
        service.deleteContact("ID01");
        assertThrows(IllegalArgumentException.class, () -> service.getContact("ID01"));
    }
    @Test
    public void testDeleteNonExistentContactThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("NONE"));
    }
    // ---------------------------------------------------------------
    // updateContact requirements
    // ---------------------------------------------------------------
    @Test
    public void testUpdateFirstNameSuccess() {
        service.updateFirstName("ID01", "Jane");
        assertEquals("Jane", service.getContact("ID01").getFirstName());
    }
    @Test
    public void testUpdateFirstNameNullThrows() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updateFirstName("ID01", null));
    }
    @Test
    public void testUpdateFirstNameTooLongThrows() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updateFirstName("ID01", "JohnJohnJohn"));
    }
    @Test
    public void testUpdateLastNameSuccess() {
        service.updateLastName("ID01", "Smith");
        assertEquals("Smith", service.getContact("ID01").getLastName());
    }
    @Test
    public void testUpdateLastNameNullThrows() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updateLastName("ID01", null));
    }
    @Test
    public void testUpdatePhoneSuccess() {
        service.updatePhone("ID01", "5556667777");
        assertEquals("5556667777", service.getContact("ID01").getPhone());
    }
    @Test
    public void testUpdatePhoneInvalidThrows() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updatePhone("ID01", "ABCDE12345"));
    }
    @Test
    public void testUpdateAddressSuccess() {
        service.updateAddress("ID01", "789 Pine Rd");
        assertEquals("789 Pine Rd", service.getContact("ID01").getAddress());
    }
    @Test
    public void testUpdateAddressTooLongThrows() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updateAddress("ID01", "This address string is way too long to be accepted here!!"));
    }
    @Test
    public void testUpdateNonExistentContactThrows() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updateFirstName("NONE", "Jane"));
    }
}
