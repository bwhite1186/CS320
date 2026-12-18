package contactservice;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {
	
	//Tests valid contact creation
	@Test
	public void testValidContactCreation() {
		
		Contact contact = new Contact(
				"12345",
				"John",
				"Doe",
				"1234567890",
				"101 Main Street"
			);
		
		assertEquals("12345", contact.getContactID());
		assertEquals("John", contact.getFirstName());
		assertEquals("Doe", contact.getLastName());
		assertEquals("1234567890", contact.getPhone());
		assertEquals("101 Main Street", contact.getAddress());
	}
	
	//Tests invalid contact ID's
	@Test
	public void testInvalidContactID() {
		assertThrows(IllegalArgumentException.class, () ->
			new Contact(null, "John", "Doe", "1234567890", "101 Main Street")
		);
		
		assertThrows(IllegalArgumentException.class, () ->
			new Contact("12345678900", "John", "Doe", "1234567890", "101 Main Street")
		);
	}
	
	//Tests invalid first name
	@Test
    public void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", null, "Doe", "1234567890", "101 Main Street")
        );

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "Fitzwilliam", "Doe", "1234567890", "101 Main Street")
        );
    }
	
	//Tests invalid last name
	@Test
    public void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", null, "1234567890", "101 Main Street")
        );

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Fitzwilliam", "1234567890", "101 Main Street")
        );
    }
	
	//Tests invalid phone number
    @Test
    public void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Doe", null, "101 Main Street")
        );

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Doe", "123456789", "101 Main Street")
        );

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Doe", "12345678900", "101 Main Street")
        );

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Doe", "123ABC7890", "101 Main Street")
        );
    }
    
    //Tests invalid address
    @Test
    public void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Doe", "1234567890", null)
        );

        assertThrows(IllegalArgumentException.class, () ->
            new Contact("12345", "John", "Doe", "1234567890", "42 P. Sherman, Wallaby Way, Sydney")
        );
    }

}
