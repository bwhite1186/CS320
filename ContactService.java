package contactservice;
import java.util.HashMap;
import java.util.Map;


public class ContactService {

	private final Map<String, Contact> contacts = new HashMap<>();
	
	//Adding a new contact
	public void addContact(Contact contact) {
		if(contact == null) {
			throw new IllegalArgumentException("Contact cannot be empty");
		}
		
		if(contacts.containsKey(contact.getContactID())) {
			throw new IllegalArgumentException("This contact ID already exists");
		}
		
		contacts.put(contact.getContactID(), contact);
	}
	
	//Deleting a contact by contactID
	public void deleteContact(String contactID) {
		if(contactID == null || !contacts.containsKey(contactID)) {
			throw new IllegalArgumentException("Contact not found");
		}
		
		contacts.remove(contactID);
	}
	
	//Updating first name
	public void updateFirstName(String contactID, String firstName) {
		getContactOrThrow(contactID).setFirstName(firstName);
	}
	
	//Updating last name
	public void updateLastName(String contactID, String lastName) {
		getContactOrThrow(contactID).setLastName(lastName);
	}
	
	//Updating phone
	public void updatePhone(String contactID, String phone) {
		getContactOrThrow(contactID).setPhone(phone);
	}
	
	//Updating address
	public void updateAddress(String contactID, String address ) {
		getContactOrThrow(contactID).setAddress(address);
	}
	
	//Finding contact by ID
	public Contact getContact(String contactID) {
		return getContactOrThrow(contactID);
	}
	
	//Helper to locate a contact
	private Contact getContactOrThrow(String contactID) {
		
		if(contactID == null || !contacts.containsKey(contactID)) {
			throw new IllegalArgumentException("Contact not found");
		}
		
		return contacts.get(contactID);
	}
}
