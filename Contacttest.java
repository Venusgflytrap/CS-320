import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class ContactTest {
    // ---------------------------------------------------------------
    // Valid construction
    // ---------------------------------------------------------------
    @Test
    public void testValidContactCreation() {
        Contact c = new Contact("ID01", "John", "Doe", "1234567890", "123 Main St");
        assertEquals("ID01",       c.getContactId());
        assertEquals("John",       c.getFirstName());
        assertEquals("Doe",        c.getLastName());
        assertEquals("1234567890", c.getPhone());
        assertEquals("123 Main St",c.getAddress());
    }
    // ---------------------------------------------------------------
    // Contact ID requirements
    // ---------------------------------------------------------------
    @Test
    public void testContactIdNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact(null, "John", "Doe", "1234567890", "123 Main St"));
    }
    @Test
    public void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345678901", "John", "Doe", "1234567890", "123 Main St"));
    }
    @Test
    public void testContactIdExactly10Characters() {
        Contact c = new Contact("1234567890", "John", "Doe", "1234567890", "123 Main St");
        assertEquals("1234567890", c.getContactId());
    }
    // ---------------------------------------------------------------
    // First name requirements
    // ---------------------------------------------------------------
    @Test
    public void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID01", null, "Doe", "1234567890", "123 Main St"));
    }
    @Test
    public void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID01", "JohnJohnJohn", "Doe", "1234567890", "123 Main St"));
    }
    @Test
    public void testFirstNameExactly10Characters() {
        Contact c = new Contact("ID01", "JohnJohnJo", "Doe", "1234567890", "123 Main St");
        assertEquals("JohnJohnJo", c.getFirstName());
    }
    // ---------------------------------------------------------------
    // Last name requirements
    // ---------------------------------------------------------------
    @Test
    public void testLastNameNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID01", "John", null, "1234567890", "123 Main St"));
    }
    @Test
    public void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID01", "John", "DoeDoeDoeDoe", "1234567890", "123 Main St"));
    }
    @Test
    public void testLastNameExactly10Characters() {
        Contact c = new Contact("ID01", "John", "DoeDoeDoeDoe".substring(0, 10), "1234567890", "123 Main St");
        assertEquals("DoeDoeDoeDoe".substring(0, 10), c.getLastName());
    }
    // ---------------------------------------------------------------
    // Phone requirements
    // ---------------------------------------------------------------
    @Test
    public void testPhoneNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID01", "John", "Doe", null, "123 Main St"));
    }
    @Test
    public void testPhoneTooShort() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID01", "John", "Doe", "12345", "123 Main St"));
    }
    @Test
    public void testPhoneTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID01", "John", "Doe", "12345678901", "123 Main St"));
    }
    @Test
    public void testPhoneContainsLetters() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID01", "John", "Doe", "12345ABCDE", "123 Main St"));
    }
    @Test
    public void testPhoneExactly10Digits() {
        Contact c = new Contact("ID01", "John", "Doe", "5555555555", "123 Main St");
        assertEquals("5555555555", c.getPhone());
    }
    // ---------------------------------------------------------------
    // Address requirements
    // ---------------------------------------------------------------
    @Test
    public void testAddressNull() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID01", "John", "Doe", "1234567890", null));
    }
    @Test
    public void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("ID01", "John", "Doe", "1234567890", "This address is way too long to be valid here!!"));
    }
    @Test
    public void testAddressExactly30Characters() {
        String addr = "123456789012345678901234567890"; // exactly 30
        Contact c = new Contact("ID01", "John", "Doe", "1234567890", addr);
        assertEquals(addr, c.getAddress());
    }
    // ---------------------------------------------------------------
    // Setter validation
    // ---------------------------------------------------------------
    @Test
    public void testSetFirstNameNull() {
        Contact c = new Contact("ID01", "John", "Doe", "1234567890", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> c.setFirstName(null));
    }
    @Test
    public void testSetLastNameTooLong() {
        Contact c = new Contact("ID01", "John", "Doe", "1234567890", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> c.setLastName("TooLongLastName"));
    }
    @Test
    public void testSetPhoneInvalid() {
        Contact c = new Contact("ID01", "John", "Doe", "1234567890", "123 Main St");
        assertThrows(IllegalArgumentException.class, () -> c.setPhone("ABCDEFGHIJ"));
    }
    @Test
    public void testSetAddressTooLong() {
        Contact c = new Contact("ID01", "John", "Doe", "1234567890", "123 Main St");
        assertThrows(IllegalArgumentException.class, () ->
            c.setAddress("This address is definitely over thirty characters long"));
    }
    @Test
    public void testSettersSuccess() {
        Contact c = new Contact("ID01", "John", "Doe", "1234567890", "123 Main St");
        c.setFirstName("Jane");
        c.setLastName("Smith");
        c.setPhone("0987654321");
        c.setAddress("456 Oak Ave");
        assertEquals("Jane",       c.getFirstName());
        assertEquals("Smith",      c.getLastName());
        assertEquals("0987654321", c.getPhone());
        assertEquals("456 Oak Ave",c.getAddress());
    }
}