package OnlineEventPackage;

public class GuestModel 
{
	private int id;
	private String name;
	private String email;
	private String phoneNo;
	private String event;
	
	public GuestModel(int id, String name, String email, String phoneNo, String event) 
	{
		
		this.id = id;
		this.name = name;
		this.email = email;
		this.phoneNo = phoneNo;
		this.event = event;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getEvent() {
		return event;
	}

	public void setEvent(String event) {
		this.event = event;
	}

}
