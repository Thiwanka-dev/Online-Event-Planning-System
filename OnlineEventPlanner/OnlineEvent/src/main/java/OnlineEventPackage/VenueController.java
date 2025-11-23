package OnlineEventPackage;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class VenueController {
	
	//Connect Data base
	private static boolean isSuccess;
	private static Connection con =null;
	private static Statement stmt =null;
	private static ResultSet rs=null;
	
	//Insert Data Function
	public static boolean insertdata (String venue, String address,String capacity,String price) {
		boolean isSuccess = false;
		try {
			//DB connection call
			con=dbConnection.getConnection();
			stmt=con.createStatement();
			
			//SQL QUERY
			String sql = "insert into venue values(0,'"+venue+"','"+address+"','"+capacity+"','"+price+"')";
			int rs = stmt.executeUpdate(sql);
			
			if(rs>0) {
				isSuccess=true;
			}
			else {
				isSuccess=false;
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}
	
	//GetById
	public static List<VenueModel>getById(String Id){
		
		 int convertedID=Integer.parseInt(Id);
		 
		
		
		 ArrayList<VenueModel>Nvenue = new ArrayList<>();
		 try {
			 //DB connection
			    con=dbConnection.getConnection();
				stmt=con.createStatement();
				
				//Query
				String sql ="select * from venue where id ='"+convertedID+"'";
				
				 rs=stmt.executeQuery(sql);
				 
				 while(rs.next()) {
					 
					 int id = rs.getInt(1);
					 String venue= rs.getString(2);
					 String address= rs.getString(3);
					 String capacity= rs.getString(4);
					 String price= rs.getString(5);
					 
					 VenueModel Vn = new VenueModel(id,venue,address,capacity,price);
					 Nvenue.add(Vn);
					 
				 }
			 
		 }catch(Exception e) {
			 e.printStackTrace();
			 
		 }
		 return Nvenue;
		 }
	//Get All Data
	public static List<VenueModel> getAllVenue(){
		
		ArrayList<VenueModel> venues=new ArrayList<>();
		try {
			//DB Connection 
			 con = dbConnection.getConnection();
			 stmt=con.createStatement();
			
			 //Query]
			 String sql="select *from venue "; 
			
			 rs=stmt.executeQuery(sql);
			 
			 while(rs.next()) {
				 
				 int id = rs.getInt(1);
				 String venue= rs.getString(2);
				 String address= rs.getString(3);
				 String capacity= rs.getString(4);
				 String price= rs.getString(5);
				 
				 VenueModel Vn = new VenueModel(id,venue,address,capacity,price);
				 venues.add(Vn);
				 
			 }
		 
	 }catch(Exception e) {
		 e.printStackTrace();
		 
	 }
	 return venues;
		}
	//Update data
	public static boolean updatedata(String  id, String venue,String address,String capacity,String price) {
		try {
			//DB Connection 
			 con = dbConnection.getConnection();
			 stmt=con.createStatement();
			 
			//Query
			 String sql="update venue set venue ='"+venue+"',address='"+address+"',capacity='"+capacity+"',price ='"+price+"'"
				+"where id ='"+id+"'";
			 
			 int rs = stmt.executeUpdate(sql);

				if(rs>0) {
					isSuccess=true;
				}
				else {
					isSuccess=false;
				}
				
			 
		}catch(Exception e) {
			 e.printStackTrace();
			 
		 }
		 return isSuccess;
		
	}
		
	//delete data
	public static boolean deletedata(String id) {
		int convID=Integer.parseInt(id);
		try {
			//DB Connection 
			 con= dbConnection.getConnection();
			 stmt=con.createStatement();
			 
			//Query
			 String sql="delete from venue where id='"+convID+"'";
			 
			 int rs = stmt.executeUpdate(sql);

				if(rs>0) {
					isSuccess=true;
				}
				else {
					isSuccess=false;
				}
				
			 
		}catch(Exception e) {
			 e.printStackTrace();
			 
		 }
		 return isSuccess;
		
	}
	}
	


