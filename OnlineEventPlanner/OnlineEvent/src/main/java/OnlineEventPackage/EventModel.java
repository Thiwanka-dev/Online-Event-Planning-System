package OnlineEventPackage;

public class EventModel {
	
	private int eventID;
	private String eventName;
	private String date;
	private String time;
	private String venue;
	private String vendor;
	
	public EventModel(int eventID, String eventName, String date, String time, String venue, String vendor) {
		
		this.eventID = eventID;
		this.eventName = eventName;
		this.date = date;
		this.time = time;
		this.venue = venue;
		this.vendor = vendor;
		
	}

	public int getEventID() {
		
		return eventID;
		
	}

	public void setEventID(int eventID) {
		
		this.eventID = eventID;
		
	}

	public String getEventName() {
		
		return eventName;
		
	}

	public void setEventName(String eventName) {
		
		this.eventName = eventName;
		
	}

	public String getDate() {
		
		return date;
		
	}

	public void setDate(String date) {
		
		this.date = date;
		
	}

	public String getTime() {
		
		return time;
		
	}

	public void setTime(String time) {
		
		this.time = time;
		
	}

	public String getVenue() {
		
		return venue;
		
	}

	public void setVenue(String venue) {
		
		this.venue = venue;
		
	}

	public String getVendor() {
		
		return vendor;
		
	}

	public void setVendor(String vendor) {
		
		this.vendor = vendor;
		
	}
	
}
