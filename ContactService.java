import java.util.HashMap;
import java.util.Map;

/**
 * Stores contacts in memory and supports add, delete, and update operations.
 */
public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null.");
        }
        String id = contact.getContactId();
        if (contacts.containsKey(id)) {
            throw new IllegalArgumentException("A contact with that ID already exists.");
        }
        contacts.put(id, contact);
    }

    public void deleteContact(String contactId) {
        if (contacts.remove(contactId) == null) {
            throw new IllegalArgumentException("Contact not found.");
        }
    }

    public void updateContact(String contactId, String firstName, String lastName,
                              String phone, String address) {
        Contact contact = getContact(contactId);
        // Validate every supplied value before changing any fields.
        Contact validated = new Contact(contactId, firstName, lastName, phone, address);
        contact.setFirstName(validated.getFirstName());
        contact.setLastName(validated.getLastName());
        contact.setPhone(validated.getPhone());
        contact.setAddress(validated.getAddress());
    }

    public void updateFirstName(String contactId, String firstName) {
        getContact(contactId).setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        getContact(contactId).setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        getContact(contactId).setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        getContact(contactId).setAddress(address);
    }

    public Contact getContact(String contactId) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact not found.");
        }
        return contact;
    }
}
