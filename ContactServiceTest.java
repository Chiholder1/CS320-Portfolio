import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Unit tests for add, delete, and update contact service operations. */
public class ContactServiceTest {
    private ContactService service;

    @BeforeEach
    void setUp() {
        service = new ContactService();
    }

    @Test
    void addContactSavesContactByUniqueId() {
        Contact contact = new Contact("C001", "Alex", "Smith", "7175551234", "10 Main St");
        service.addContact(contact);
        assertSame(contact, service.getContact("C001"));
        service.addContact(new Contact("C002", "Sam", "Lee", "7175554321", "2 Oak St"));
        assertEquals("Sam", service.getContact("C002").getFirstName());
    }

    @Test
    void addContactRejectsDuplicateIdsAndNullContacts() {
        service.addContact(new Contact("C001", "Alex", "Smith", "7175551234", "10 Main St"));
        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(new Contact("C001", "Sam", "Lee", "7175554321", "2 Oak St")));
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
        assertEquals("Alex", service.getContact("C001").getFirstName());
    }

    @Test
    void deleteContactRemovesOnlyMatchingId() {
        service.addContact(new Contact("C001", "Alex", "Smith", "7175551234", "10 Main St"));
        service.addContact(new Contact("C002", "Sam", "Lee", "7175554321", "2 Oak St"));
        service.deleteContact("C001");
        assertThrows(IllegalArgumentException.class, () -> service.getContact("C001"));
        assertEquals("Sam", service.getContact("C002").getFirstName());
    }

    @Test
    void deleteUnknownContactThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("missing"));
    }

    @Test
    void updateContactChangesAllAllowedFieldsButNotId() {
        service.addContact(new Contact("C001", "Alex", "Smith", "7175551234", "10 Main St"));
        service.updateContact("C001", "Jordan", "Jones", "8001234567", "20 Elm St");
        Contact updated = service.getContact("C001");
        assertAll(
            () -> assertEquals("C001", updated.getContactId()),
            () -> assertEquals("Jordan", updated.getFirstName()),
            () -> assertEquals("Jones", updated.getLastName()),
            () -> assertEquals("8001234567", updated.getPhone()),
            () -> assertEquals("20 Elm St", updated.getAddress())
        );
    }

    @Test
    void individualUpdateMethodsChangeRequestedFields() {
        service.addContact(new Contact("C001", "Alex", "Smith", "7175551234", "10 Main St"));
        service.updateFirstName("C001", "Jordan");
        service.updateLastName("C001", "Jones");
        service.updatePhone("C001", "8001234567");
        service.updateAddress("C001", "20 Elm St");
        Contact updated = service.getContact("C001");
        assertAll(
            () -> assertEquals("Jordan", updated.getFirstName()),
            () -> assertEquals("Jones", updated.getLastName()),
            () -> assertEquals("8001234567", updated.getPhone()),
            () -> assertEquals("20 Elm St", updated.getAddress())
        );
    }

    @Test
    void updateRejectsInvalidValuesWithoutPartiallyChangingContact() {
        service.addContact(new Contact("C001", "Alex", "Smith", "7175551234", "10 Main St"));
        assertThrows(IllegalArgumentException.class,
            () -> service.updateContact("C001", "Jordan", "Jones", "wrong", "20 Elm St"));
        Contact original = service.getContact("C001");
        assertAll(
            () -> assertEquals("Alex", original.getFirstName()),
            () -> assertEquals("Smith", original.getLastName()),
            () -> assertEquals("7175551234", original.getPhone()),
            () -> assertEquals("10 Main St", original.getAddress())
        );
        assertThrows(IllegalArgumentException.class,
            () -> service.updateFirstName("C001", "12345678901"));
    }

    @Test
    void updateUnknownContactThrowsException() {
        assertThrows(IllegalArgumentException.class,
            () -> service.updateContact("missing", "Alex", "Smith", "7175551234", "10 Main St"));
        assertThrows(IllegalArgumentException.class,
            () -> service.updateAddress("missing", "20 Elm St"));
    }
}
