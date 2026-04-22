import java.util.HashMap;
import java.util.Map;
public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();
    // Add a new contact; throws exception if ID already exists
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact must not be null.");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("A contact with this ID already exists.");
        }
        contacts.put(contact.getContactId(), contact);
    }
    // Delete a contact by contactId
    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact not found.");
        }
        contacts.remove(contactId);
    }
    // Update firstName by contactId
    public void updateFirstName(String contactId, String firstName) {
        getContactOrThrow(contactId).setFirstName(firstName);
    }
    // Update lastName by contactId
    public void updateLastName(String contactId, String lastName) {
        getContactOrThrow(contactId).setLastName(lastName);
    }
    // Update phone by contactId
    public void updatePhone(String contactId, String phone) {
        getContactOrThrow(contactId).setPhone(phone);
    }
    // Update address by contactId
    public void updateAddress(String contactId, String address) {
        getContactOrThrow(contactId).setAddress(address);
    }
    // Retrieve a contact by contactId (for testing/verification)
    public Contact getContact(String contactId) {
        return getContactOrThrow(contactId);
    }
    private Contact getContactOrThrow(String contactId) {
        Contact c = contacts.get(contactId);
        if (c == null) {
            throw new IllegalArgumentException("Contact not found.");
        }
        return c;
    }
}
