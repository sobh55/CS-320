package contact;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {

    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();

        contact = new Contact(
                "12345",
                "John",
                "Smith",
                "1234567890",
                "123 Main Street");

        service.addContact(contact);
    }

    @Test
    void testAddContact() {
        assertEquals("12345",
                service.getContact("12345").getContactId());
    }

    @Test
    void testDuplicateContactId() {
        Contact duplicate = new Contact(
                "12345",
                "Jane",
                "Doe",
                "0987654321",
                "456 Main Street");

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(duplicate);
        });
    }

    @Test
    void testDeleteContact() {
        service.deleteContact("12345");

        assertThrows(IllegalArgumentException.class, () -> {
            service.getContact("12345");
        });
    }

    @Test
    void testUpdateFirstName() {
        service.updateFirstName("12345", "Michael");

        assertEquals("Michael",
                service.getContact("12345").getFirstName());
    }

    @Test
    void testUpdateLastName() {
        service.updateLastName("12345", "Johnson");

        assertEquals("Johnson",
                service.getContact("12345").getLastName());
    }

    @Test
    void testUpdatePhone() {
        service.updatePhone("12345", "5555555555");

        assertEquals("5555555555",
                service.getContact("12345").getPhone());
    }

    @Test
    void testUpdateAddress() {
        service.updateAddress("12345", "456 Oak Street");

        assertEquals("456 Oak Street",
                service.getContact("12345").getAddress());
    }

    @Test
    void testUpdateInvalidContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateFirstName("99999", "Mike");
        });
    }

    @Test
    void testDeleteInvalidContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("99999");
        });
    }
}

