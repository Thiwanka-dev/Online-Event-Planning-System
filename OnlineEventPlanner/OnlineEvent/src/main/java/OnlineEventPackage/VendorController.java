package OnlineEventPackage;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VendorController {
	
	//ConnectDB
	private static Connection con = null;
	private static Statement stmt = null;
	private static ResultSet rs = null;
	
	
	//Insert Data 
	public static boolean insertdata (String name, String email, String servicetype, String phone, BigDecimal price, String experience) {
		
		boolean isSuccess = false;
		
		try {
			//DB CONNECTION CALL
			con=dbConnection.getConnection();
			stmt=con.createStatement();
			
			//Query
			String sql = "INSERT INTO vendor VALUES(0,'"+name+"','"+email+"','"+servicetype+"','"+phone+"',"+price+", '"+experience+"')";
			
			int rs = stmt.executeUpdate(sql);
			if(rs>0) {
				isSuccess = true;
			}
			else {
				isSuccess = false;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	
	
	//GetById
	public static List<VendorModel> getById (String Id){
		
		int convertedID = Integer.parseInt(Id);
		
		ArrayList <VendorModel> vendor = new ArrayList<>();
		
		try {
			//DB CONNECTION
			con=dbConnection.getConnection();
			stmt=con.createStatement();
			
			//Query
			String sql = "SELECT * FROM vendor where id = '"+convertedID+"'";
			
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int id = rs.getInt(1);
				String name = rs.getString(2);
				String email = rs.getString(3);
				String servicetype = rs.getString(4);
				String phone = rs.getString(5);
				BigDecimal price = rs.getBigDecimal(6);
				String experience = rs.getString(7);
				
				VendorModel ev = new VendorModel(id, name, email, servicetype, phone, price, experience);
				vendor.add(ev);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return vendor;
	}
	
	
	//GetAll Data
	public static List<VendorModel> getAllData(){
		
		ArrayList <VendorModel> vendors = new ArrayList<>();
		
		try {
			//DB CONNECTION
			con=dbConnection.getConnection();
			stmt=con.createStatement();
			
			//Query
			String sql = "SELECT * FROM vendor";
			
			
			rs = stmt.executeQuery(sql);
			
			while(rs.next()) {
				int id = rs.getInt(1);
				String name = rs.getString(2);
				String email = rs.getString(3);
				String servicetype = rs.getString(4);
				String phone = rs.getString(5);
				BigDecimal price = rs.getBigDecimal(6);
				String experience = rs.getString(7);
				
				VendorModel ev = new VendorModel(id, name, email, servicetype, phone, price, experience);
				vendors.add(ev);
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return vendors;
		
	}
	
	
	
	//Update Data
	public static boolean upadatedata(String id, String name, String email, String servicetype, String phone, BigDecimal price, String experience) {
		
		int convertedId = Integer.parseInt(id);
		
		boolean isSuccess = false;
		
		try {
			//DB CONNECTION
			con=dbConnection.getConnection();
			stmt=con.createStatement();
			
			
			//Query
			String sql = "UPDATE vendor SET " +
		             "name='" + name + "', " +
		             "email='" + email + "', " +
		             "servicetype='" + servicetype + "', " +
		             "phone='" + phone + "', " +
		             "price=" + price + ", " +
		             "experience='" + experience + "' " +
		             "WHERE id=" + convertedId;

			
			int rs = stmt.executeUpdate(sql);
			
			if(rs>0) {
				isSuccess = true;
			}
			else {
				isSuccess = false;
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return isSuccess;
	}
	
	
	
	//Delete Data
	public static boolean deletedata(String id) {
		
		int convertedId = Integer.parseInt(id);
		
		boolean isSuccess = false; 
		
		try {
			//DB CONNECTION
			con=dbConnection.getConnection();
			stmt=con.createStatement();
			
			
			//Query
			String sql = "DELETE FROM vendor WHERE id='"+convertedId+"'";
			
			int rs = stmt.executeUpdate(sql);
			
			if(rs>0) {
				isSuccess = true;
			}
			else {
				isSuccess = false;
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return isSuccess;
	}
}
