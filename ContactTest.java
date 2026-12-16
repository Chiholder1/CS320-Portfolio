import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/** Unit tests for the Contact class and its five required fields. */
public class ContactTest {
    private Contact sampleContact() {
        return new Contact("C001", "Alex", "Smith", "7175551234", "10 Main St");
    }

    @Test
    void validContactStoresAllFields() {
        Contact contact = sampleContact();
        assertAll(
            () -> assertEquals("C001", contact.getContactId()),
            () -> assertEquals("Alex", contact.getFirstName()),
            () -> assertEquals("Smith", contact.getLastName()),
            () -> assertEquals("7175551234", contact.getPhone()),
            () -> assertEquals("10 Main St", contact.getAddress())
        );
    }

    @Test
    void contactIdMustBeNonNullAndAtMostTenCharacters() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact(null, "Alex", "Smith", "7175551234", "10 Main St"));
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("12345678901", "Alex", "Smith", "7175551234", "10 Main St"));
        assertEquals(10, new Contact("1234567890", "Alex", "Smith", "7175551234", "10 Main St")
            .getContactId().length());
        // The ID is final, and the Contact class has no setContactId method.
    }

    @Test
    void firstNameMustBeNonNullAndAtMostTenCharacters() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("C001", null, "Smith", "7175551234", "10 Main St"));
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("C001", "12345678901", "Smith", "7175551234", "10 Main St"));
        assertEquals("1234567890", new Contact("C001", "1234567890", "Smith",
            "7175551234", "10 Main St").getFirstName());
        Contact contact = sampleContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("12345678901"));
        assertEquals("Alex", contact.getFirstName());
    }

    @Test
    void lastNameMustBeNonNullAndAtMostTenCharacters() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("C001", "Alex", null, "7175551234", "10 Main St"));
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("C001", "Alex", "12345678901", "7175551234", "10 Main St"));
        assertEquals("1234567890", new Contact("C001", "Alex", "1234567890",
            "7175551234", "10 Main St").getLastName());
        Contact contact = sampleContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("12345678901"));
        assertEquals("Smith", contact.getLastName());
    }

    @Test
    void phoneMustContainExactlyTenDigits() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("C001", "Alex", "Smith", null, "10 Main St"));
        for (String invalid : new String[] {"123456789", "12345678901", "123-456-7890", "abcdefghij"}) {
            assertThrows(IllegalArgumentException.class,
                () -> new Contact("C001", "Alex", "Smith", invalid, "10 Main St"));
        }
        Contact contact = sampleContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("bad"));
        assertEquals("7175551234", contact.getPhone());
        contact.setPhone("0123456789");
        assertEquals("0123456789", contact.getPhone());
    }

    @Test
    void addressMustBeNonNullAndAtMostThirtyCharacters() {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("C001", "Alex", "Smith", "7175551234", null));
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("C001", "Alex", "Smith", "7175551234", "A".repeat(31)));
        assertEquals(30, new Contact("C001", "Alex", "Smith", "7175551234",
            "A".repeat(30)).getAddress().length());
        Contact contact = sampleContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress("A".repeat(31)));
        assertEquals("10 Main St", contact.getAddress());
    }

    @Test
    void validSettersUpdateFieldsWithoutChangingId() {
        Contact contact = sampleContact();
        contact.setFirstName("Jordan");
        contact.setLastName("Jones");
        contact.setPhone("8001234567");
        contact.setAddress("20 Elm St");
        assertAll(
            () -> assertEquals("C001", contact.getContactId()),
            () -> assertEquals("Jordan", contact.getFirstName()),
            () -> assertEquals("Jones", contact.getLastName()),
            () -> assertEquals("8001234567", contact.getPhone()),
            () -> assertEquals("20 Elm St", contact.getAddress())
        );
    }
    @Test
    void identifierIsDeclaredFinal() throws NoSuchFieldException {
        assertTrue(java.lang.reflect.Modifier.isFinal(
                Contact.class.getDeclaredField("contactId").getModifiers()));
    }

}
