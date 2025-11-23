package OnlineEventPackage;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class GuestController 
{
	//Connect DB
		private static boolean isSuccess;
		private static Connection con = null;
		private static Statement stmt = null;
		private static ResultSet rs = null;

		//Insert Data Function
		public static boolean insertData(String name, String email, String phoneNo, String event) 
		{
		    boolean isSuccess = false;
		    try {
		        //DB connection call
		        con = dbConnection .getConnection();
		        stmt = con.createStatement();

		        //SQL QUERY
		        String sql = "insert into guest values(0, '" + name + "', '" + email + "', '" + phoneNo + "', '" + event + "')";
		        
		        //connection checking
		        int result = stmt.executeUpdate(sql);
		        
		        if(result > 0) 
		        {
		            isSuccess = true;
		        }
		    } 
		    
		    catch (SQLException e) 
		    {
		        e.printStackTrace();
		    } 
		    return isSuccess;
		}
		
		
		// GetById
		public static List<GuestModel> getById(String Id) 
		{
			int convertedID = Integer.parseInt(Id);
		
			ArrayList<GuestModel> guest1 = new ArrayList<>();
		    Connection con = null;
		    Statement stmt = null;
		    ResultSet rs = null;

		    try 
		    {
		        //DB connection call
		        con = dbConnection .getConnection();
		        stmt = con.createStatement();
		        
		        String sql = "SELECT * FROM guest WHERE id = '" + convertedID + "'";
		        rs = stmt.executeQuery(sql);

		        while (rs.next()) 
		        {
		            int id = rs.getInt(1);
		            String name = rs.getString(2);
		            String email = rs.getString(3);
		            String phoneNo = rs.getString(4);
		            String event = rs.getString(5);
		            
		            GuestModel bk = new GuestModel(id, name, email,phoneNo, event);
		            guest1.add(bk);
		        }
		    }   
		        
		    catch(Exception e) 
		    {   
		       e.printStackTrace();
		    }
		           
		    return guest1;
		}
		
		//get all data
		public static List<GuestModel> getAllGuest() 
		{
		    List<GuestModel> guests2 = new ArrayList<>();
		    
		    try 
		    {
		        // DBConnection call
		        con = dbConnection .getConnection();
		        stmt = con.createStatement();
		        
		        String sql = "SELECT * FROM guest";
		        rs = stmt.executeQuery(sql);

		        while (rs.next()) 
		        {
		            int id = rs.getInt(1);
		            String name = rs.getString(2);
		            String email = rs.getString(3);
		            String phoneNo = rs.getString(4);
		            String event = rs.getString(5);
		            
		            GuestModel bk = new GuestModel(id, name, email,phoneNo, event);
		            guests2.add(bk);
		        }
		    }   
		        
		    catch(Exception e) 
		    {   
		       e.printStackTrace();
		    }
		           
		    return guests2;
		    
		}  
		
		
		//update data
		
		 public static boolean updateData(String id, String name, String email, String phoneNo,String event) 
		 {
		       
		        try 
		        {
		            // DB Connection call
		            con = dbConnection .getConnection();
		            stmt = con.createStatement();

		            // SQL Query 
		            String sql = "UPDATE guest SET name='" + name + "', email='" + email + "', phoneNo='" + phoneNo +  "', event='" + event +"'" 
		            +"WHERE id='" + id + "'";

		            int rs = stmt.executeUpdate(sql);

		            if (rs > 0) 
		            {
		                isSuccess = true;
		            }
		        } 
		        
		        catch (Exception e) 
		        {
		            e.printStackTrace();
		            isSuccess = false;
		        } 
		        
		        
		        return isSuccess;
		    }
		 
		 //delete data
		 
		 public static boolean deletedata(String id)
		 {
			 // Convert String id to int
	            int convID = Integer.parseInt(id);
	            
	            try
	            {
	                // DB Connection call
	                con = dbConnection .getConnection();
	                stmt = con.createStatement();
	                
	                // SQL Query (fixed space between 'delete from')
	                String sql = "DELETE FROM guest WHERE id=" + convID;
	                
	                int rs = stmt.executeUpdate(sql);
	                
	                if (rs > 0) 
	                {
	                    isSuccess = true;
	                }
	                
	                else
	                {
	                	isSuccess = false;
	                }
	            
	             }
		        
	            catch (Exception e) 
	            {
	                e.printStackTrace();
	                isSuccess = false;
	            } 
	            
	            return isSuccess;
			 
		 }


}
