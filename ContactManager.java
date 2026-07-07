import java.util.*;

public class ContactManager {

    private HashMap<String, Contact> phoneMap = new HashMap<>();
    private HashMap<String, ArrayList<String>> nameMap = new HashMap<>();

    private String normalize(String phone) {
        return phone.replaceAll("[^0-9]", "");
    }

    // Add Contact
    public String addContact(Contact contact) {

        String phone = normalize(contact.phone);

        phoneMap.put(phone, contact);

        if (!nameMap.containsKey(contact.name)) {
            nameMap.put(contact.name, new ArrayList<>());
        }

        nameMap.get(contact.name).add(phone);

        return "Contact Added Successfully.";
    }

    // Search By Phone
    public String searchByPhone(String phone) {

        phone = normalize(phone);

        Contact contact = phoneMap.get(phone);

        if (contact == null) {
            return "Contact Not Found.";
        }

        String result = "";

        result += "Name : " + contact.name + "\n";
        result += "Phone : " + contact.phone + "\n";

        if (contact instanceof BusinessContact) {
            result += "Type : Business Contact\n";
        } else {
            result += "Type : Personal Contact\n";
        }

        return result;
    }

    // Display All
    public String displayAll() {

        if (phoneMap.isEmpty()) {
            return "No Contacts Available.";
        }

        String result = "";

        for (Contact contact : phoneMap.values()) {

            result += "Name : " + contact.name + "\n";
            result += "Phone : " + contact.phone + "\n";

            if (contact instanceof BusinessContact) {
                result += "Type : Business Contact\n";
            } else {
                result += "Type : Personal Contact\n";
            }

            result += "-------------------------\n";
        }

        return result;
    }

    // Delete Contact
    public String deleteContact(String phone) {

        phone = normalize(phone);

        Contact contact = phoneMap.remove(phone);

        if (contact == null) {
            return "Contact Not Found.";
        }

        nameMap.get(contact.name).remove(phone);

        if (nameMap.get(contact.name).isEmpty()) {
            nameMap.remove(contact.name);
        }

        return "Contact Deleted Successfully.";
    }
}