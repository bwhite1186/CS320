package contactservice;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {
	
	private ContactService service;
	private Contact contact;
	
	@BeforeEach
	public void setUp() {
		service = new ContactService();
		contact = new Contact(
			"12345",
			"John",
			"Doe",
			"1234567890",
			"101 Main Street"
		);	
	}
	
	//Tests adding a contact
	@Test
    public void testAddContact() {
        service.addContact(contact);
        assertEquals(contact, service.getContact("12345"));
    }

    //Tests adding duplicate contact IDs
    @Test
    public void testAddDuplicateContact() {
        service.addContact(contact);
        Contact duplicate = new Contact(
            "12345",
            "Jane",
            "Doe",
            "0987654321",
            "202 2nd Street"
        );

        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(duplicate)
        );
    }

    //Tests adding a null contact
    @Test
    public void testAddNullContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.addContact(null)
        );
    }

    //Tests deleting a contact
    @Test
    public void testDeleteContact() {
        service.addContact(contact);
        service.deleteContact("12345");
        assertThrows(IllegalArgumentException.class, () ->
            service.getContact("12345")
        );
    }
    
    //Tests deleting a contact that doesn't exist
    @Test
    public void testDeleteMissingContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.deleteContact("99999")
        );
    }

    //Tests updating first name
    @Test
    public void testUpdateFirstName() {
        service.addContact(contact);
        service.updateFirstName("12345", "Jane");
        assertEquals("Jane", service.getContact("12345").getFirstName());
    }

    //Tests updating last name
    @Test
    public void testUpdateLastName() {
        service.addContact(contact);
        service.updateLastName("12345", "Hancock");
        assertEquals("Hancock", service.getContact("12345").getLastName());
    }

    //Tests updating phone
    @Test
    public void testUpdatePhone() {
        service.addContact(contact);
        service.updatePhone("12345", "0987654321");
        assertEquals("0987654321", service.getContact("12345").getPhone());
    }

    //Tests updating address
    @Test
    public void testUpdateAddress() {
        service.addContact(contact);
        service.updateAddress("12345", "456 Oak Street");
        assertEquals("456 Oak Street", service.getContact("12345").getAddress());
    }

    //Tests invalid updates
    @Test
    public void testInvalidUpdates() {
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () ->
            service.updateFirstName("12345", "Fitzwilliam")
        );

        assertThrows(IllegalArgumentException.class, () ->
            service.updateLastName("12345", "Fitzwilliam")
        );

        assertThrows(IllegalArgumentException.class, () ->
            service.updatePhone("12345", "12345")
        );

        assertThrows(IllegalArgumentException.class, () ->
            service.updateAddress("12345", "42 P. Sherman, Wallaby Way, Sydney")
        );
    }

    //Tests updating a contact that doesn't exist
    @Test
    public void testUpdateMissingContact() {
        assertThrows(IllegalArgumentException.class, () ->
            service.updateFirstName("99999", "Jane")
        );
    }

}
