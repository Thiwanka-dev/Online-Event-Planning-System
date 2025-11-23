package OnlineEventPackage;

import java.math.BigDecimal;

public class VendorModel {
	
	private int id;
	private String name;
	private String email;
	private String servicetype;
	private String phone;
	private BigDecimal price;
	private String experience;
	
	public VendorModel(int id, String name, String email, String servicetype, String phone, BigDecimal price, String experience) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.servicetype = servicetype;
		this.phone = phone;
		this.price = price;
		this.experience = experience;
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

	public String getServicetype() {
		return servicetype;
	}

	public void setServicetype(String servicetype) {
		this.servicetype = servicetype;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}
		
	
}



