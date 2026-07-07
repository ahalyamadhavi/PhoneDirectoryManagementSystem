

	public class BusinessContact extends Contact {

	    private String company;

	    public BusinessContact(String name, String phone, String company) {
	        super(name, phone);
	        this.company = company;
	    }

	    @Override
	    public void getType() {
	        System.out.println("Type : Business Contact");
	        System.out.println("Company : " + company);
	    }
	}


