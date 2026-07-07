
public abstract class Contact {
	

	    protected String name;
	    protected String phone;

	    public Contact(String name, String phone) {
	        this.name = name;
	        this.phone = phone;
	    }

	    public void display() {
	        System.out.println("Name : " + name);
	        System.out.println("Phone : " + phone);
	    }

	    public abstract void getType();
	}


