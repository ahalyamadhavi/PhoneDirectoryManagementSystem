
	public class PersonalContact extends Contact {

	    public PersonalContact(String name, String phone) {
	        super(name, phone);
	    }

	    @Override
	    public void getType() {
	        System.out.println("Type : Personal Contact");
	    }
	}


