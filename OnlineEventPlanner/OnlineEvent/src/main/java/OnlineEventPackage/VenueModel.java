package OnlineEventPackage;

public class VenueModel {
	
	private int id;
	private  String venue;
	private String address;
	private String capacity;
	private String price;
	public VenueModel(int id, String venue, String address, String capacity, String price) {
		super();
		this.id = id;
		this.venue = venue;
		this.address = address;
		this.capacity = capacity;
		this.price = price;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getVenue() {
		return venue;
	}
	public void setVenue(String venue) {
		this.venue = venue;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getCapacity() {
		return capacity;
	}
	public void setCapacity(String capacity) {
		this.capacity = capacity;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	
	

	
	
	
	

}
